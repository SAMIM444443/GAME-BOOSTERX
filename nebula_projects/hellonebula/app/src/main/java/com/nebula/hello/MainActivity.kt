    package com.nebula.hello

    import android.app.Activity
    import android.os.Bundle
    import android.widget.Button
import android.widget.TextView

    class MainActivity : Activity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)
        val title = findViewById<TextView>(R.id.tvTitle)
        val status = findViewById<TextView>(R.id.tvStatus)
        val btn = findViewById<Button>(R.id.btnAction)
        title?.text = "HelloNebula"
        var taps = 0
        btn?.setOnClickListener {
            taps++
            status?.text = AppUtils.formatLaunchStatus(taps)
        }
        }
    }