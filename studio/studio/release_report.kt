package com.miyaho.rpgstudio

fun buildReleaseReport(keys: Set<String>, zoneId: String, assetTypes: List<String>, act: Int, minLv: Int, maxLv: Int, scaling: Double, runs: Int, hasWarpSphere: Boolean): String {
    val primaryAsset = assetTypes.firstOrNull { isValidAssetType(it) } ?: "INVALID"
    val gate = evaluateBuildGate(keys, primaryAsset, act, zoneId, minLv, maxLv, scaling, runs, hasWarpSphere)
    val manifest = buildAssetManifest(act, zoneId, assetTypes, hasWarpSphere)
    return "$gate|count=${(manifest["assets"] as List<*>).size}"
}
