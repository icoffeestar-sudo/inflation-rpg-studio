package com.miyaho.rpgstudio

fun isZoneReady(keys: Set<String>, act: Int, minLv: Int, maxLv: Int, hasWarpSphere: Boolean): Boolean {
    return hasRequiredZoneKeys(keys) && isValidLevelRange(minLv, maxLv) && canAccessZone(act, hasWarpSphere)
}
