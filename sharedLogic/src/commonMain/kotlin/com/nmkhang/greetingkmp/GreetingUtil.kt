package com.nmkhang.greetingkmp

import kotlin.random.Random

fun sayHello(to: String): String {
    val firstWord = if (Random.nextBoolean()) "Hi!" else "Hello!"

    return "$firstWord Guess what this is! > ${to.reversed()}!"
}