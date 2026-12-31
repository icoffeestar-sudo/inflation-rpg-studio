package com.miyaho.rpgstudio

fun checkSaveReady(keys: Set<String>, assetType: String, act: Int, minLv: Int, maxLv: Int, scaling: Double, hasWarpSphere: Boolean): String {
    if (!isValidAssetType(assetType)) return "INVALID_ASSET"
    if (!isRebirthScalingValid(scaling)) return "INVALID_SCALING"
    if (!isZoneReady(keys, act, minLv, maxLv, hasWarpSphere)) return "ZONE_LOCKED_OR_INVALID"
    return "OK"
}
