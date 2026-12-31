package com.miyaho.rpgstudio

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val keys = setOf("act", "zone_id", "level_range", "drops", "rebirth_scaling")
        val report = buildReleaseReport(keys, "world_zone_01", listOf("맵", "몹", "무기", "방어구", "악세서리"), 1, 1, 100, 0.10, 0, false)
        setContentView(TextView(this).apply { text = report })
    }
}
