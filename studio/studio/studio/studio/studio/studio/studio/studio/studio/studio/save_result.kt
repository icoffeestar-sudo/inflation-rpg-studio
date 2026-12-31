package com.miyaho.rpgstudio

fun buildSaveStatus(keys: Set<String>, assetType: String, act: Int, zoneId: String, minLv: Int, maxLv: Int, scaling: Double, hasWarpSphere: Boolean): String {
    val status = checkSaveReady(keys, assetType, act, minLv, maxLv, scaling, hasWarpSphere)
    val file = zoneFileName(act, zoneId)
    return "$status:$file"
}
