package com.github.primechord.ui.pages.editor

import com.codeborne.selenide.Selenide.element

object EditorPage {
    fun getProjectHash(): String {
        val href = element("link[rel='canonical']")
            .getAttribute("href") ?: error("Unable to get project hash")
        return href.substringAfter("key=").substringBefore("&")
    }
}
