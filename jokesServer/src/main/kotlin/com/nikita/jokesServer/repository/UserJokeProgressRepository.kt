package com.nikita.jokesServer.repository

import com.nikita.jokesServer.model.UserJokeProgress
import jakarta.transaction.Transactional
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository


@Repository
interface UserJokeProgressRepository : JpaRepository<UserJokeProgress, Long> {

    @Modifying
    @Transactional
    @Query("DELETE FROM UserJokeProgress ujp WHERE ujp.user.id = :userId")
    fun deleteByUserId(@Param("userId") userId: Long): Int
}