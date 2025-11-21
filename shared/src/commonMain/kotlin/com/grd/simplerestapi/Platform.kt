package com.grd.simplerestapi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform