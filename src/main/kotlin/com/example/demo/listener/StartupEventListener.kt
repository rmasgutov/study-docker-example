package com.example.demo.listener

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component


@Component
class StartupEventListener {
    @Value("\${app.name}")
    private var appName: String? = null

    @EventListener(ApplicationReadyEvent::class)
    fun handleStartup(event: ApplicationReadyEvent) {
        println("Context started at: " + event.timestamp)
        println("Some env var: $appName")
    }
}