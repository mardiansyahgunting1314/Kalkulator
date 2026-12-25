package com.arboy.kalkulator

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.arboy.kalkulator.databinding.ViewLanguageBinding

/**
 * Menghubungkan tombol bahasa. AppCompat menyimpan pilihan dan memuat ulang layar;
 * sebelum ada pilihan, aplikasi mengikuti bahasa ponsel.
 */
fun ViewLanguageBinding.setUpLanguageSwitcher() {
    val current = root.context.getString(R.string.language_code)
    root.check(if (current == "id") btnId.id else btnEn.id)
    btnId.setOnClickListener { setLanguage("id") }
    btnEn.setOnClickListener { setLanguage("en") }
}

private fun setLanguage(tag: String) =
    AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(tag))
