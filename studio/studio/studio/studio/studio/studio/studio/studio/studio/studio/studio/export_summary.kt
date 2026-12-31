package com.miyaho.rpgstudio

fun buildExportSummary(keys: Set<String>, assetType: String, act: Int, zoneId: String, minLv: Int, maxLv: Int, scaling: Double, runs: Int, hasWarpSphere: Boolean): String {
    val saveInfo = buildSaveStatus(keys, assetType, act, zoneId, minLv, maxLv, scaling, hasWarpSphere)
    val mult = rebirthMultiplier(runs)
    return "$saveInfo|x$mult"
}
