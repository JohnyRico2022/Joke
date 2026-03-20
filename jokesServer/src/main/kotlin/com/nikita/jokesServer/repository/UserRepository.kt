package com.nikita.jokesServer.repository

import com.nikita.jokesServer.model.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, Long> {
    fun findByUserUuid(userUuid: String): User?
}