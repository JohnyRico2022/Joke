package com.nikita.jokesServer.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime


@Entity
@Table(name = "jokes")
data class Joke(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, length = 1000)
    val text: String = "",

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    val category: JokeCategory = JokeCategory.NORRIS,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
)