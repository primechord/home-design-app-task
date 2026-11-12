package com.github.primechord.ui.selenide

import com.codeborne.selenide.Selenide.`$x`
import com.codeborne.selenide.SelenideElement

fun x(selector: String): SelenideElement = `$x`(selector)
