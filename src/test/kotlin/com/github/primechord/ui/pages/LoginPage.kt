package com.github.primechord.ui.pages

import com.codeborne.selenide.Selenide.element

object LoginPage {
    fun signIn(login: String, password: String) {
        element("""input[name="email"]""").sendKeys(login)
        element("""input[name="password"]""").sendKeys(password)
        element("""button[data-rum-target="auth-submit"]""").click()
    }
}
