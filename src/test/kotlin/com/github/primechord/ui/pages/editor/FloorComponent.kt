package com.github.primechord.ui.pages.editor

import com.codeborne.selenide.Condition.visible
import com.codeborne.selenide.Selenide
import com.codeborne.selenide.Selenide.element

object FloorComponent {
    const val SOME_ITEM_ACTION = "[data-testid='item-menu-action-remove']"
    const val EMPIRICAL_Y_OFFSET = 40

    fun assertAnyItemNotPresent() = element(SOME_ITEM_ACTION).shouldNotBe(visible)
    fun assertAnyItemPresent() {
        val canvas = element(".canvas3d canvas").shouldBe(visible)
        Selenide.actions()
            .moveToElement(canvas, 0, EMPIRICAL_Y_OFFSET)
            .click()
            .perform()

        element(SOME_ITEM_ACTION).shouldBe(visible)
    }
}
