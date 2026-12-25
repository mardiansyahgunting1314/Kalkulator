package com.arboy.kalkulator

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.arboy.kalkulator.databinding.ActivityIntroBinding

/** Perkenalan singkat. Muncul sekali di awal, dan bisa dibuka lagi dari halaman Tentang. */
class IntroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityIntroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.language.setUpLanguageSwitcher()

        preferences(this).edit().putBoolean(KEY_SEEN, true).apply()
        binding.btnStart.setOnClickListener { finish() }
    }

    companion object {
        private const val KEY_SEEN = "intro_seen"

        fun isSeen(context: Context) = preferences(context).getBoolean(KEY_SEEN, false)

        private fun preferences(context: Context) =
            context.getSharedPreferences("kalkula", Context.MODE_PRIVATE)
    }
}
