package com.miyaho.rpgstudio

fun prepareCustomZone(act: Int, zoneId: String, minLv: Int, maxLv: Int, drops: List<String>, assetType: String, runs: Int, hasWarpSphere: Boolean): Map<String, Any> {
    require(isValidAssetType(assetType)) { "Unsupported asset type: $assetType" }
    require(canAccessZone(act, hasWarpSphere)) { "Warp sphere required for act >= 6" }
    val payload = buildWorldPayload(act, zoneId, minLv, maxLv, drops, hasWarpSphere).toMutableMap()
    payload["rebirth_multiplier"] = rebirthMultiplier(runs)
    return payload
}
