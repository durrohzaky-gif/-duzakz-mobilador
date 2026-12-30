package com.duzakz.mobilador

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val btnToggle = findViewById<Button>(R.id.btnToggleOverlay)

        val profile = JSONObject().apply {
            put("dpi_target", 450)
            put("auto_drag_strength", 250)
            put("recoil_dampening", 200)
        }

        val hasFF = isPackageInstalled("com.dts.freefireth") || isPackageInstalled("com.dts.freefiremax")
        tvStatus.text = "FF Terdeteksi: ${if (hasFF) "Ya" else "Tidak"} | DPI: ${profile.getInt("dpi_target")}"

        btnToggle.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            } else {
                startService(Intent(this, OverlayService::class.java))
                tvStatus.text = "Overlay aktif (Auto-Drag/Recoil siap diatur)"
            }
        }
    }

    private fun isPackageInstalled(pkg: String): Boolean = try {
        packageManager.getPackageInfo(pkg, 0)
        true
    } catch (_: Exception) {
        false
    }
}
