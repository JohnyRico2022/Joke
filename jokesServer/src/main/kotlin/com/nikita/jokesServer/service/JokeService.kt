package com.nikita.jokesServer.service

import com.nikita.jokesServer.model.JokeCategory
import com.nikita.jokesServer.model.User
import com.nikita.jokesServer.model.UserJokeProgress
import com.nikita.jokesServer.repository.JokeRepository
import com.nikita.jokesServer.repository.UserJokeProgressRepository
import com.nikita.jokesServer.repository.UserRepository
import jakarta.transaction.Transactional
import java.util.Random
import org.springframework.stereotype.Service

@Service
class JokeService(
    private val userRepository: UserRepository,
    private val jokeRepository: JokeRepository,
    private val progressRepository: UserJokeProgressRepository
) {



    @Transactional
    fun getJokeForUser(userUuid: String, category: JokeCategory): Map<String, Any> {
        // Находим или создаём пользователя
        var user = userRepository.findByUserUuid(userUuid)
        if (user == null) {
            user = User(userUuid = userUuid)
            user = userRepository.save(user)
        }

        //TODO В последствии переделать на запрос по категориям
        // Получаем ВСЕ шутки категории
        val allJokes = jokeRepository.findByCategory(category)

        // Получаем список ID уже показанных шуток этому пользователю
        // (для простоты загружаем все прогрессы пользователя и фильтруем в памяти)
        val shownJokeIds = progressRepository.findAll()
            .filter { it.user.id == user.id }
            .filter { it.joke.category == category }
            .map { it.joke.id }
            .toSet()

        // Фильтруем: оставляем только те, что ещё не показывали
        val unseenJokes = allJokes.filter { it.id !in shownJokeIds }

        // Если все шутки показаны
        if (unseenJokes.isEmpty()) {
            val total = jokeRepository.countByCategory(category)
            return mapOf(
                "text" to "Шуток в этой категории больше нет! 😅",
                "category" to category.name,
                "allShown" to true,
                "totalJokes" to total,
                "remaining" to 0
            )
        }

        // Выбираем случайную из не показанных
        val joke = unseenJokes.random()

        // Записываем что показали эту шутку
        val progress = UserJokeProgress(
            user = user,
            joke = joke
        )
        progressRepository.save(progress)

        return mapOf(
            "text" to joke.text,
            "jokeId" to joke.id,
            "category" to category.name,
            "allShown" to false,
            "remaining" to unseenJokes.size - 1
        ) as Map<String, Any>
    }


    @Transactional
    fun resetProgress(userUuid: String): Map<String, String> {
        val user = userRepository.findByUserUuid(userUuid)
        if (user == null)
            return mapOf("status" to "user not found")

        progressRepository.deleteByUserId(user.id!!)
        return mapOf("status" to "progress reset")
    }
}