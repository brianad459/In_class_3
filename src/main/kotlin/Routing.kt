package com.example

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.http.content.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Server is online at Lehman College.")
        }


        get("/greet/{name}") {
            val name = call.parameters["name"]
            call.respondText("Hello, $name! Welcome to CMP 269.")
        }

        get("/grade/{studentId}") {
            val grades = mapOf(
                "123" to 95,
                "456" to 82
            )
            val studentId = call.parameters["studentId"]
            val grade = grades[studentId]
            if (grade != null) {
                call.respondText("Student ID: $studentId, Grade: $grade")
            } else {
                call.respond(
                    HttpStatusCode.NotFound,
                    "Student not found"
                )
            }
        }
        // Static plugin. Try to access `/static/index.html`
        staticResources("/static", "static")


        }
    }

