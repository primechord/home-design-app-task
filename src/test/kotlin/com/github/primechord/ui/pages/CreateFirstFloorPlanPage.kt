package com.github.primechord.ui.pages

import com.codeborne.selenide.Selenide.element

object CreateFirstFloorPlanPage {
    fun createFromScratch() = element("button.scratch").click()
}
