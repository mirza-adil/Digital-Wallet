package com.mirza.digitalwallet

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform