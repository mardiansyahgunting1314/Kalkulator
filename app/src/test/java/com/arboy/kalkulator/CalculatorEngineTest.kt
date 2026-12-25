package com.arboy.kalkulator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

class CalculatorEngineTest {

    /** '=' menghitung, '<' menghapus satu karakter, selain itu diketik apa adanya. */
    private fun type(keys: String) = CalculatorEngine().apply {
        keys.forEach {
            when (it) {
                in '0'..'9' -> digit(it)
                '.' -> dot()
                '=' -> equal()
                '<' -> backspace()
                else -> operator(it)
            }
        }
    }

    @Test
    fun `menghitung semua operator dengan urutan yang benar`() {
        assertEquals("14", type("2+3×4=").expression)
        assertEquals("2.5", type("10÷4=").expression)
        assertEquals("−3", type("5−8=").expression)
        assertEquals("1", type("10%3=").expression)
    }

    @Test
    fun `hasil desimal dirapikan`() {
        assertEquals("0.3", type("0.1+0.2=").expression)
        assertEquals("0", type("5−5=").expression)
    }

    @Test
    fun `hasil sementara hanya muncul jika hitungan lengkap`() {
        assertNull(type("12").preview())
        assertNull(type("12+").preview())
        assertEquals("15", type("12+3").preview())
        assertEquals("13", type("12+34<<1").preview())
    }

    @Test
    fun `setelah hasil, angka memulai baru dan operator melanjutkan`() {
        assertEquals("7", type("2+3=7").expression)
        assertEquals("10", type("2+3=×2=").expression)
        assertEquals("−6", type("2−5=×2=").expression)
    }

    @Test
    fun `ketikan yang keliru dirapikan`() {
        assertEquals("5×", type("5+×").expression)
        assertEquals("1.23", type("1.2.3").expression)
        assertEquals("0.5", type(".5").expression)
        assertEquals("5", type("05").expression)
        assertEquals("−", type("×−+").expression)
    }

    @Test
    fun `operator di ujung diabaikan`() {
        assertEquals("5", type("5+=").expression)
        assertEquals("3", type("1+2×").preview())
    }

    @Test
    fun `setelah bagi nol ketikan bisa dilanjutkan`() {
        val engine = type("5÷0")
        assertNull(engine.preview())
        assertTrue(engine.dividedByZero)
        assertFalse(type("−").apply { equal() }.dividedByZero)
        assertEquals("10", type("5÷0.5").preview())
    }

    @Test
    fun `bagi nol dan hitungan belum lengkap ditolak tanpa menghapus ketikan`() {
        for (keys in listOf("5÷0", "5%0", "−")) {
            val engine = type(keys)
            assertFalse(engine.equal())
            assertEquals(keys, engine.expression)
        }
        assertTrue(CalculatorEngine().equal())
    }

    @Test
    fun `hitungan sama dan tetap terbaca setelah bahasa diganti`() {
        val original = Locale.getDefault()
        try {
            for ((from, to) in listOf("id" to "en", "en" to "id")) {
                Locale.setDefault(Locale(from))
                val before = type("1234.5+0.25")
                assertEquals("1234.75", before.preview())

                // Layar dimuat ulang dalam bahasa lain dengan ketikan yang sama.
                Locale.setDefault(Locale(to))
                val after = CalculatorEngine(before.expression, before.isResult)
                assertEquals("1234.75", after.preview())
                assertTrue(after.equal())
                after.operator('×')
                after.digit('2')
                assertEquals("2469.5", after.preview())
            }
        } finally {
            Locale.setDefault(original)
        }
    }

    @Test
    fun `hasil sangat besar masih bisa dilanjutkan`() {
        assertEquals("10000000001", type("100000×100000=+1=").expression)
        val engine = type("999999999999×999999999999=")
        engine.operator('÷')
        engine.digit('1')
        assertTrue(engine.equal())
    }
}
