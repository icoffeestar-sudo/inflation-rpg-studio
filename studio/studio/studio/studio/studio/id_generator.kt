package com.miyaho.rpgstudio

fun buildAssetId(act: Int, assetType: String, slug: String): String {
    require(isValidAssetType(assetType)) { "Unsupported asset type: $assetType" }
    val cleanSlug = slug.trim().lowercase().replace(Regex("[^a-z0-9_-]"), "_")
    return "act${act}_${assetType}_${cleanSlug}"
}
