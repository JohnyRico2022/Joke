package com.nikita.jokesServer

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class JokesServerApplication

fun main(args: Array<String>) {
	runApplication<JokesServerApplication>(*args)
	println("🚀 Сервер запущен! http://localhost:8080")
	println("📊 H2 Console: http://localhost:8080/h2-console")
}
