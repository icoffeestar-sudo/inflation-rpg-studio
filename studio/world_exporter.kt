package com.miyaho.rpgstudio

fun buildWorldPayload(act: Int, zoneId: String, minLv: Int, maxLv: Int, drops: List<String>, hasWarpSphere: Boolean): Map<String, Any> {
    val unlocked = act < 6 || hasWarpSphere
    return mapOf("act" to act, "zone_id" to zoneId, "level_range" to listOf(minLv, maxLv), "drops" to drops, "rebirth_scaling" to 0.10, "act6_unlocked" to unlocked)
}
