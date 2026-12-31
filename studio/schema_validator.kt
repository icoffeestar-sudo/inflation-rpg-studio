package com.miyaho.rpgstudio

private val allowedAssets = setOf("맵", "몹", "무기", "방어구", "악세서리")
private val requiredKeys = setOf("act", "zone_id", "level_range", "drops", "rebirth_scaling")

fun isValidAssetType(assetType: String): Boolean = assetType in allowedAssets
fun hasRequiredZoneKeys(keys: Set<String>): Boolean = requiredKeys.all { it in keys }
fun isRebirthScalingValid(rate: Double): Boolean = rate == 0.10
fun canAccessZone(act: Int, hasWarpSphere: Boolean): Boolean = act < 6 || hasWarpSphere
