package com.miyaho.rpgstudio

fun isValidLevelRange(minLv: Int, maxLv: Int): Boolean {
    return minLv >= 1 && maxLv >= minLv
}
