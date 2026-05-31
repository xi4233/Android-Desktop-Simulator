package com.win11.desktop.window

import androidx.compose.runtime.*
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class WindowState {
    NORMAL, MINIMIZED, MAXIMIZED
}

class AppWindow(
    val id: String,
    val title: String,
    val icon: @Composable () -> Unit,
    val content: @Composable () -> Unit,
    initialX: Dp = 60.dp,
    initialY: Dp = 40.dp,
    initialWidth: Dp = 480.dp,
    initialHeight: Dp = 360.dp,
    initialState: WindowState = WindowState.NORMAL
) {
    var x by mutableStateOf(initialX)
    var y by mutableStateOf(initialY)
    var width by mutableStateOf(initialWidth)
    var height by mutableStateOf(initialHeight)
    var state by mutableStateOf(initialState)
    var zIndex by mutableFloatStateOf(0f)
    var isFocused by mutableStateOf(false)
    var visible by mutableStateOf(false)
    var isClosing by mutableStateOf(false)
    var isDragging by mutableStateOf(false)

    var savedX by mutableStateOf(initialX)
    var savedY by mutableStateOf(initialY)
    var savedWidth by mutableStateOf(initialWidth)
    var savedHeight by mutableStateOf(initialHeight)
}

class WindowManager {
    private val _windows = mutableStateListOf<AppWindow>()
    val windows: List<AppWindow> get() = _windows

    private var nextZIndex = 0f

    fun openWindow(window: AppWindow) {
        val existing = _windows.find { it.id == window.id }
        if (existing != null) {
            if (existing.state == WindowState.MINIMIZED) {
                existing.state = WindowState.NORMAL
            }
            focusWindow(existing.id)
            return
        }
        window.zIndex = nextZIndex++
        window.isFocused = true
        window.isClosing = false
        window.visible = false
        _windows.forEach { it.isFocused = false }
        _windows.add(window)
    }

    fun closeWindow(id: String) {
        val window = _windows.find { it.id == id } ?: return
        window.isClosing = true
        window.visible = false
    }

    fun removeWindow(id: String) {
        _windows.removeAll { it.id == id }
        if (_windows.isNotEmpty() && _windows.none { it.isFocused }) {
            _windows.maxByOrNull { it.zIndex }?.isFocused = true
        }
    }

    fun focusWindow(id: String) {
        _windows.forEach { it.isFocused = (it.id == id) }
        val window = _windows.find { it.id == id } ?: return
        window.zIndex = nextZIndex++
        if (window.state == WindowState.MINIMIZED) {
            window.x = window.savedX
            window.y = window.savedY
            window.width = window.savedWidth
            window.height = window.savedHeight
            window.state = WindowState.NORMAL
            window.visible = true
        }
    }

    fun minimizeWindow(id: String) {
        val window = _windows.find { it.id == id } ?: return
        if (window.state != WindowState.MINIMIZED) {
            window.savedX = window.x
            window.savedY = window.y
            window.savedWidth = window.width
            window.savedHeight = window.height
        }
        window.state = WindowState.MINIMIZED
        window.isFocused = false
        if (_windows.any { it.state != WindowState.MINIMIZED }) {
            _windows.filter { it.state != WindowState.MINIMIZED }.maxByOrNull { it.zIndex }?.isFocused = true
        }
    }

    fun maximizeWindow(id: String) {
        val window = _windows.find { it.id == id } ?: return
        if (window.state == WindowState.MAXIMIZED) {
            window.x = window.savedX
            window.y = window.savedY
            window.width = window.savedWidth
            window.height = window.savedHeight
            window.state = WindowState.NORMAL
        } else {
            window.savedX = window.x
            window.savedY = window.y
            window.savedWidth = window.width
            window.savedHeight = window.height
            window.state = WindowState.MAXIMIZED
        }
        focusWindow(id)
    }

    fun updatePosition(id: String, x: Dp, y: Dp) {
        val window = _windows.find { it.id == id } ?: return
        window.x = x
        window.y = y
    }

    fun updateSize(id: String, width: Dp, height: Dp) {
        val window = _windows.find { it.id == id } ?: return
        window.width = width
        window.height = height
    }

    val nonMinimizedWindows: List<AppWindow> get() = _windows.filter { it.state != WindowState.MINIMIZED }
}
