package com.nikita.jokesServer

import com.nikita.jokesServer.model.JokeCategory
import com.nikita.jokesServer.service.JokeService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class JokeController(
    private val jokeService: JokeService
) {

//    /api/v1/joke/statham
//    /api/v1/joke/norris
//    /api/v1/joke/random

    // 🥋 Чак Норрис
    @GetMapping("/joke/norris")
    fun getNorrisJoke(@RequestParam userId: String): Map<String, Any> {
        require(userId.isNotBlank() && userId.length <= 100) { "Invalid userId" }
        return jokeService.getJokeForUser(userId, JokeCategory.NORRIS)
    }

    // 🥊 Джейсон Стетхем
    @GetMapping("/joke/statham")
    fun getStathamJoke(@RequestParam userId: String): Map<String, Any> {
        require(userId.isNotBlank() && userId.length <= 100) { "Invalid userId" }
        return jokeService.getJokeForUser(userId, JokeCategory.STATHAM)
    }

    // 💻 Айтишные
    @GetMapping("/joke/it")
    fun getItJoke(@RequestParam userId: String): Map<String, Any> {
        require(userId.isNotBlank() && userId.length <= 100) { "Invalid userId" }
        return jokeService.getJokeForUser(userId, JokeCategory.IT)
    }

    // 🎲 Случайная из любой категории
    @GetMapping("/joke/random")
    fun getRandomJoke(@RequestParam userId: String): Map<String, Any> {
        require(userId.isNotBlank() && userId.length <= 100) { "Invalid userId" }
        val randomCategory = JokeCategory.entries.random()
        return jokeService.getJokeForUser(userId, randomCategory)
    }

    // 🔄 Сброс прогресса
    @PostMapping("/joke/reset")
    fun resetProgress(@RequestParam userId: String): Map<String, String> {
        require(userId.isNotBlank() && userId.length <= 100) { "Invalid userId" }
        return jokeService.resetProgress(userId)
    }



    /*private val jokes = listOf(
        "Почему программисты путают Хэллоуин и Рождество? Потому что Oct 31 == Dec 25.",
        "Идут два байта по дороге. Один говорит: 'Слушай, а у меня бит чешется!'",
        "— Алло, это техподдержка? — Да. — У меня компьютер не включается. — А в розетку включали? — А там дырочки...",
        "Программист не любит природу. Там слишком много багов.",
        "Жизнь — это баг, а мы — фича, которую никто не заказывал."
    )

private val jokesStatham = listOf(
    "Настоящий мужчина, как ковер тети Зины — с каждым годом лысеет.",
    "Мама учила не ругаться матом, но жизнь научила не ругаться матом при маме.",
     "Если тебе где-то не рады в рваных носках, то и в целых туда идти не стоит.",
    "«Жи-ши» пиши от души.",
    "Никогда не доверяйте таксистам, ведь они могут вас подвезти.",
    "Однажды городской тип купил поселок. Теперь это поселок городского типа.",
    "Позвоночник знаешь? Я позвонил.",
    "Сила не в бабках. Ведь бабки уже старые и слабые.",
    "Запомни: всего одна ошибка — и ты ошибся.",
    "Заблудился в лесу — иди домой.",
    "Мне плевать на критику очередного нытика. Со мной братва и двор. Вот моя политика.",
    "Если закрыть глаза, становится темно.",
    "Работа не волк. Никто не волк. Только волк — волк"
    )

    private val jokesNorris = listOf(
        "Коронавирус был вынужден провести две недели на самоизоляции, после того как заразил Чака Норриса.",
        "Чак Норрис бросил гранату и убил 50 человек. А потом она взорвалась.",
        "Чаку Норрису 76 лет. За эти годы он изрядно потрепал жизнь...",
        "Чак Норрис может убить двух охотников одним зайцем.",
        "Чак Норрис вырвал страницу из Фейсбука.",
        "Чак Норрис поймал всех покемонов с помощью домашнего телефона.",
        "Чак Норрис засунул два пальца в разетку и убил ток.",
        "- Сколько отжиманий может сделать Чак Норрис?\n - Все!",
        "Когда Чак Норрис залез в берлогу, медведи подвинулись.",
        "Чак Норрис вчера играл на гитаре... и выиграл",
    )

    @GetMapping("/api/v1/joke/random") // Адрес: localhost:8080/api/v1/joke
    fun getJoke(): Map<String, String> {
        val randomJoke = jokes.random()
        return mapOf("text" to randomJoke)
    }


    @GetMapping("/api/v1/joke/stathem") // Адрес: localhost:8080/api/v1/joke
    fun getJokeStathem(): Map<String, String> {
        val randomJoke = jokesStatham.random()
        return mapOf("text" to randomJoke)
    }

    @GetMapping("/api/v1/joke/norris") // Адрес: localhost:8080/api/v1/joke
    fun getJokeNorris(): Map<String, String> {
        val randomJoke = jokesNorris.random()
        return mapOf("text" to randomJoke)
    }*/

}