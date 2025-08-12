package com.jhony.cuentaregresivaapp

import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import androidx.appcompat.app.AppCompatActivity
import android.widget.RelativeLayout
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var tvCountdown: TextView
    private lateinit var rootLayout: RelativeLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvCountdown = findViewById(R.id.tvCountdown)
        rootLayout = findViewById(R.id.rootLayout)

        val totalTime = 60000L // 60,000 ms = 60 segundos
        val interval = 1000L // 1 segundo

        val timer = object : CountDownTimer(totalTime, interval) {
            override fun onTick(millisUntilFinished: Long) {
                val secondsLeft = millisUntilFinished / 1000
                tvCountdown.text = secondsLeft.toString()

                // Cambiar color en los 30 segundos restantes
                if (secondsLeft == 30L) {
                    rootLayout.setBackgroundColor(Color.YELLOW)
                    tvCountdown.setTextColor(Color.RED)
                }
            }

            override fun onFinish() {
                tvCountdown.text = "¡Tiempo!"
                rootLayout.setBackgroundColor(Color.GREEN)
                tvCountdown.setTextColor(Color.BLACK)
            }
        }
        timer.start()
    }
}
