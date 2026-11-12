package com.github.primechord.ui.pages.editor

import com.github.primechord.ui.selenide.x

object FloatButtons {
    fun selectViewMode(mode: EditorViewMode) = x(mode.locator).click()
}

enum class EditorViewMode(val locator: String) {
    MODE_2D("""//button[normalize-space()='2D']"""),
    MODE_3D("""//button[normalize-space()='3D']""")
}
