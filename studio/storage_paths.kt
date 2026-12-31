package com.miyaho.rpgstudio

fun zoneFileName(act: Int, zoneId: String): String {
    val cleanId = zoneId.replace(Regex("[^a-zA-Z0-9_-]"), "_")
    return "act${act}_${cleanId}.json"
}
