
package com.nebula.hello

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.animation.AnimationUtils
import android.view.animation.AlphaAnimation
import android.view.animation.ScaleAnimation
import android.widget.Button
import android.widget.TextView
import android.widget.LinearLayout
import android.widget.FrameLayout
import android.widget.ProgressBar
import android.widget.ImageView
import android.widget.Toast
import android.os.Vibrator
import android.os.Build
import android.os.VibrationEffect

class MainActivity : Activity() {

    private var taps = 0
    private lateinit var root: LinearLayout
    private lateinit var title: TextView
    private lateinit var status: TextView
    private lateinit var counter: TextView
    private lateinit var btn: Button
    private lateinit var loading: LinearLayout

    private val handler = Handler(Looper.getMainLooper())

    private val green = Color.rgb(0, 230, 118)
    private val dark = Color.rgb(10, 15, 20)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        taps = getPreferences(Context.MODE_PRIVATE)
            .getInt("saved_taps", 0)

        showLoadingScreen()
    }

    private fun background(color: Int, radius: Float): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
        }
    }

    private fun showLoadingScreen() {

        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(dark)
        }

        val logo = TextView(this).apply {
            text = "✦"
            textSize = 76f
            gravity = Gravity.CENTER
            setTextColor(green)
            typeface = Typeface.DEFAULT_BOLD
        }

        val logoAnimation = ScaleAnimation(
            0.5f, 1f, 0.5f, 1f,
            1, 0.5f, 1, 0.5f
        ).apply {
            duration = 900
            fillAfter = true
        }

        logo.startAnimation(logoAnimation)

        val name = TextView(this).apply {
            text = "NEBULA"
            textSize = 30f
            letterSpacing = 0.22f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "A New Experience Begins"
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
        }

        val progress = ProgressBar(this).apply {
            isIndeterminate = true
            indeterminateTintList =
                android.content.res.ColorStateList.valueOf(green)
        }

        screen.addView(logo)
        screen.addView(name)
        screen.addView(subtitle)

        screen.addView(progress,
            LinearLayout.LayoutParams(55, 55).apply {
                topMargin = 35
            })

        setContentView(screen)

        handler.postDelayed({
            showMainScreen()
        }, 1800)
    }

    private fun showMainScreen() {

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 35, 24, 25)
            setBackgroundColor(dark)
        }

        val logo = TextView(this).apply {
            text = "✦"
            textSize = 48f
            gravity = Gravity.CENTER
            setTextColor(green)
        }

        title = TextView(this).apply {
            text = "HelloNebula"
            textSize = 29f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }

        val tagline = TextView(this).apply {
            text = "Welcome to your new experience"
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
        }

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 25, 22, 25)
            background = background(
                Color.rgb(24, 34, 40), 28f
            )
        }

        status = TextView(this).apply {
            text = "Nebula is ready!"
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(green)
        }

        counter = TextView(this).apply {
            text = "Total Actions: $taps"
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        btn = Button(this).apply {
            text = "GET STARTED"
            textSize = 15f
            isAllCaps = false
            setTextColor(Color.BLACK)
            background = background(green, 35f)
            elevation = 8f
        }

        val reset = Button(this).apply {
            text = "Reset Counter"
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = background(
                Color.rgb(42, 52, 60), 30f
            )
        }

        card.addView(status)
        card.addView(counter)

        root.addView(logo)
        root.addView(title)
        root.addView(tagline)

        root.addView(card,
            LinearLayout.LayoutParams(
                -1, -2
            ).apply {
                topMargin = 45
                bottomMargin = 25
            })

        root.addView(btn,
            LinearLayout.LayoutParams(-1, 58).apply {
                bottomMargin = 12
            })

        root.addView(reset,
            LinearLayout.LayoutParams(-1, 52))

        btn.setOnClickListener {
            taps++

            counter.text = "Total Actions: $taps"
            status.text = AppUtils.formatLaunchStatus(taps)

            getPreferences(Context.MODE_PRIVATE)
                .edit()
                .putInt("saved_taps", taps)
                .apply()

            animateView(btn)
            vibrate()
        }

        reset.setOnClickListener {
            taps = 0
            counter.text = "Total Actions: 0"
            status.text = "Counter reset successfully!"

            getPreferences(Context.MODE_PRIVATE)
                .edit()
                .putInt("saved_taps", 0)
                .apply()

            Toast.makeText(
                this,
                "Counter Reset!",
                Toast.LENGTH_SHORT
            ).show()

            vibrate()
        }

        val fade = AlphaAnimation(0f, 1f).apply {
            duration = 700
        }

        root.startAnimation(fade)

        setContentView(root)
    }

    private fun animateView(view: View) {
        val animation = ScaleAnimation(
            0.94f, 1f, 0.94f, 1f,
            1, 0.5f, 1, 0.5f
        ).apply {
            duration = 180
        }
        view.startAnimation(animation)
    }

    private fun vibrate() {
        try {
            val vibrator =
                getSystemService(VIBRATOR_SERVICE) as Vibrator

            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(
                    VibrationEffect.createOneShot(
                        35,
                        VibrationEffect.DEFAULT_AMPLITUDE
                    )
                )
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(35)
            }
        } catch (e: Exception) {
            // Ignore vibration errors
        }
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
