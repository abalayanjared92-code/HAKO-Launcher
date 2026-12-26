package com.hako.launcher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 9, 9)
    private val panel = Color.rgb(23, 23, 23)
    private val white = Color.WHITE
    private val muted = Color.rgb(160, 160, 160)
    private lateinit var version: Spinner
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv() and
            View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR.inv()
        showHome()
    }

    private fun base(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setBackgroundColor(bg)
        setPadding(dp(22), dp(28), dp(22), dp(18))
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }

    private fun add(parent: LinearLayout, view: View, top: Int = 0) {
        parent.addView(view, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(top) })
    }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(16), dp(16), dp(16))
        background = android.graphics.drawable.GradientDrawable().apply {
            setColor(panel); cornerRadius = dp(18).toFloat()
        }
    }

    private fun button(label: String, filled: Boolean = false, action: () -> Unit): TextView =
        text(label, 15f, if (filled) bg else white, true).apply {
            gravity = Gravity.CENTER
            setPadding(dp(14), dp(15), dp(14), dp(15))
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(if (filled) white else panel)
                cornerRadius = dp(14).toFloat()
            }
            setOnClickListener { action() }
        }

    private fun showHome() {
        val page = base()
        add(page, text("HAKO", 32f, white, true))
        add(page, text("MINECRAFT JAVA • ANDROID", 10f, muted, true), 3)
        add(page, text("Your game. Your settings.", 15f, muted), 24)

        val versionCard = card()
        add(versionCard, text("GAME VERSION", 11f, muted, true))
        version = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("1.21.11", "1.21.10", "1.21.8", "1.21.1", "1.20.4", "1.20.1"))
        }
        add(versionCard, version, 8)
        add(page, versionCard, 18)

        val play = button("PLAY", true) {
            status.text = "Launcher interface ready. Minecraft runtime is not connected yet."
        }
        add(page, play, 18)

        val settingsCard = card()
        add(settingsCard, text("QUICK SETTINGS", 11f, muted, true))
        add(settingsCard, text("Performance profile", 14f, white, true), 14)
        val profile = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("Smooth PvP", "Balanced", "Visual quality"))
        }
        add(settingsCard, profile, 4)
        add(settingsCard, text("Render distance", 14f, white, true), 14)
        val distance = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("4 chunks", "6 chunks", "8 chunks", "10 chunks"))
        }
        add(settingsCard, distance, 4)
        add(page, settingsCard, 14)

        status = text("Prototype build • No game files are included", 12f, muted)
        add(page, status, 18)
        add(page, text("VERSIONS     MODS     SETTINGS", 11f, muted, true), 24)

        setContentView(ScrollView(this).apply { addView(page) })
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
}
