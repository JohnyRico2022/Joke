package com.nikita.jokesServer.repository

import com.nikita.jokesServer.model.Joke
import com.nikita.jokesServer.model.JokeCategory
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository


@Repository
interface JokeRepository : JpaRepository<Joke, Long> {

    // Простой метод - считать шутки по категории
    fun countByCategory(category: JokeCategory): Long

    // Простой метод - получить все шутки категории
    fun findByCategory(category: JokeCategory): List<Joke>

   /* @Query("""
        SELECT j FROM Joke j 
        WHERE j.category = :category 
        AND j.id NOT IN (
            SELECT ujp.joke.id FROM UserJokeProgress ujp 
            WHERE ujp.user.id = :userId
        )
        ORDER BY FUNCTION('RANDOM')
    """)
    fun findRandomUnshownByCategory(
        @Param("userId") userId: Long,
        @Param("category") JokeCategory
    ): Joke?

    @Query("""
        SELECT COUNT(j) FROM Joke j 
        WHERE j.category = :category 
        AND j.id NOT IN (
            SELECT ujp.joke.id FROM UserJokeProgress ujp 
            WHERE ujp.user.id = :userId
        )
    """)
    fun countUnshownByCategory(
        @Param("userId") userId: Long,
        @Param("category") JokeCategory
    ): Long*/
}