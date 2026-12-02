 package com.zyon.ffmax

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(10, 10, 12))
        }

        val title = TextView(this).apply {
            text = "ZYON FF MAX"
            textSize = 28f
            setTextColor(Color.rgb(214, 180, 90))
            gravity = Gravity.CENTER
        }

        layout.addView(title)

        val modules = listOf(
            "Aimbot",
            "ESP",
            "Skeleton",
            "Aimlock",
            "No Recoil",
            "Speed Hack"
        )

        modules.forEach { module ->
            val toggle = Switch(this).apply {
                text = module
                textSize = 17f
                setTextColor(Color.WHITE)
                setPadding(10, 20, 10, 20)
            }

            layout.addView(toggle)
        }

        setContentView(layout)
    }
}
