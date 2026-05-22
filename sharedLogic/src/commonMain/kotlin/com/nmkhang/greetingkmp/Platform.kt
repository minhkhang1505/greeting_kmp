package com.nmkhang.greetingkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform