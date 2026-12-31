package com.miyaho.rpgstudio

fun toZoneJson(act: Int, zoneId: String, minLv: Int, maxLv: Int, drops: List<String>, rebirthScaling: Double = 0.10): String {
    val dropList = drops.joinToString(",") { "\"$it\"" }
    return """{"act":$act,"zone_id":"$zoneId","level_range":[$minLv,$maxLv],"drops":[$dropList],"rebirth_scaling":$rebirthScaling}"""
}
