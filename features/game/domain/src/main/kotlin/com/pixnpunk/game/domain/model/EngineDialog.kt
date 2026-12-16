package com.pixnpunk.game.domain.model

sealed interface EngineDialog {
    data class Message(val text: String, val id: Long = 0L) : EngineDialog
    data class Input(val prompt: String, val id: Long = 0L) : EngineDialog
    data class Picture(val imagePath: VfsPath, val id: Long = 0L) : EngineDialog
    data class Menu(val items: List<InteractableItem>, val id: Long = 0L) : EngineDialog
    data class Error(val details: String, val id: Long = 0L) : EngineDialog
    data object PreviousGameRunning : EngineDialog
}
