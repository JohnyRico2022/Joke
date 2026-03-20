package com.nikita.jokesServer.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint
import java.time.LocalDateTime


@Entity
@Table(
    name = "user_joke_progress",
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["user_id", "joke_id"])
    ]
)
class UserJokeProgress(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User = User(),

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "joke_id", nullable = false)
    val joke: Joke = Joke(),

    @Column(nullable = false)
    val shownAt: LocalDateTime = LocalDateTime.now()
)


/*
Решение 2 (Правильное для продакшена): Плагин kotlin-jpa
Этот плагин автоматически генерирует no-arg конструкторы для @Entity классов, чтобы не писать = "" везде.
Если хочешь сделать "по-взрослому":
В build.gradle добавь плагин
plugins {
    // ... твои плагины ...
    id 'org.jetbrains.kotlin.plugin.jpa' version '1.9.20'  // <-- Добавь это
}
Теперь можно убрать = "" из моделей — плагин сам создаст конструктор.*/
