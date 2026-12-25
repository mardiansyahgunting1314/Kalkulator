package com.arboy.kalkulator

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.arboy.kalkulator.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.language.setUpLanguageSwitcher()

        val version = packageManager.getPackageInfo(packageName, 0).versionName
        binding.versionTv.text = getString(R.string.about_version, version)
        binding.btnBack.setOnClickListener { finish() }
        binding.btnGuide.setOnClickListener {
            startActivity(Intent(this, IntroActivity::class.java))
        }
        binding.linkTv.setOnClickListener { openGitHub() }
    }

    /** Dibuka oleh browser, jadi aplikasi ini tidak butuh izin internet. */
    private fun openGitHub() {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.about_url))))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.about_no_browser, Toast.LENGTH_SHORT).show()
        }
    }
}
