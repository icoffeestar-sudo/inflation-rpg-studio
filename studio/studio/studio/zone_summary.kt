package com.miyaho.rpgstudio

fun formatZoneSummary(act: Int, zoneId: String, minLv: Int, maxLv: Int, runs: Int, hasWarpSphere: Boolean): String {
    val mult = rebirthMultiplier(runs)
    val gate = if (canAccessZone(act, hasWarpSphere)) "OPEN" else "LOCKED"
    return "Act $act | $zoneId | Lv.$minLv-$maxLv | x$mult | $gate"
}
