package com.miyaho.rpgstudio

fun canEditAsset(assetType: String, act: Int, hasWarpSphere: Boolean): Boolean {
    return isValidAssetType(assetType) && canAccessZone(act, hasWarpSphere)
}
