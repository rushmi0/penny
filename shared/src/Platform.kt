package org.rushmi0.penny

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
