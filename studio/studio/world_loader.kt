package com.miyaho.rpgstudio

fun validateLoadedZone(keys: Set<String>, act: Int, hasWarpSphere: Boolean): Boolean {
    return hasRequiredZoneKeys(keys) && canAccessZone(act, hasWarpSphere)
}
