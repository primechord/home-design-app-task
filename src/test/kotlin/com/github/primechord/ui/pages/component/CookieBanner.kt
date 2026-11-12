package com.github.primechord.ui.pages.component

import com.codeborne.selenide.Selenide.element

object CookieBanner {
    fun accept() = element("#onetrust-accept-btn-handler").click()
}
