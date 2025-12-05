package org.sonukg.fullstack_task_app

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "fullstack_task_app",
    ) {
        App()
    }
}