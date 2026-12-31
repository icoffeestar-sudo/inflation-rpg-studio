package com.miyaho.rpgstudio

fun evaluateBuildGate(keys: Set<String>, assetType: String, act: Int, zoneId: String, minLv: Int, maxLv: Int, scaling: Double, runs: Int, hasWarpSphere: Boolean): String {
    val status = checkSaveReady(keys, assetType, act, minLv, maxLv, scaling, hasWarpSphere)
    val summary = buildExportSummary(keys, assetType, act, zoneId, minLv, maxLv, scaling, runs, hasWarpSphere)
    val verdict = if (status == "OK") "PASS" else "BLOCK"
    return "$verdict|$summary"
}
