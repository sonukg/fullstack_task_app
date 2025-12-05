package org.sonukg.fullstack_task_app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform