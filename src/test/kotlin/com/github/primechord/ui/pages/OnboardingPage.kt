package com.github.primechord.ui.pages

import com.github.primechord.ui.selenide.x

object OnboardingPage {
    fun skip() = x("//button[normalize-space()='Skip']").click()
}
