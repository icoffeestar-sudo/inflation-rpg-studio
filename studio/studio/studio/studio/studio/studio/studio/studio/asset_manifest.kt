package com.miyaho.rpgstudio

fun buildAssetManifest(act: Int, zoneId: String, assetTypes: List<String>, hasWarpSphere: Boolean): Map<String, Any> {
    val validAssets = assetTypes.filter { isValidAssetType(it) }.distinct()
    val fileName = zoneFileName(act, zoneId)
    val unlocked = canAccessZone(act, hasWarpSphere)
    return mapOf("file_name" to fileName, "assets" to validAssets, "act6_unlocked" to unlocked)
}
