package com.arboy.kalkulator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CalculatorEngineTest {

    private fun type(keys: String) = CalculatorEngine().apply { press(keys) }

    private fun CalculatorEngine.press(keys: String) {
        keys.forEach { key ->
            when (key) {
                in '0'..'9' -> inputDigit(key.toString())
                '.' -> inputDot()
                '=' -> evaluate()
                '<' -> backspace()
                else -> inputOperator(key.toString())
            }
        }
    }

    @Test
    fun showsAPreviewWithoutTrailingZero() {
        val calculator = type("2+2")
        assertEquals("2+2", calculator.expression)
        assertEquals("=4", calculator.result)
    }

    @Test
    fun keepsDecimals() {
        assertEquals("=2.5", type("5/2").result)
    }

    @Test
    fun ignoresASecondDotInTheSameNumber() {
        assertEquals("1.23", type("1.2.3").expression)
        assertEquals("1.5+2.5", type("1.5+2..5").expression)
    }

    @Test
    fun ignoresLeadingAndRepeatedOperators() {
        assertEquals("5+1", type("*5+-1").expression)
        assertEquals(".", type(".+").expression)
    }

    @Test
    fun partialInputHasNoResult() {
        assertNull(type(".").result)
        assertEquals(".", type(".=").expression)
        assertNull(type("=").result)
    }

    @Test
    fun equalsIgnoresATrailingOperator() {
        val calculator = type("5+=")
        assertEquals("5", calculator.expression)
        assertEquals("=5", calculator.result)
    }

    @Test
    fun continuesFromTheResult() {
        val calculator = type("2+2=*3=")
        assertEquals("12", calculator.expression)
    }

    @Test
    fun negativeResultCanBeReused() {
        assertEquals("=-1", type("2-5=+2").result)
    }

    @Test
    fun largeResultCanBeReused() {
        assertEquals("=10000000001", type("100000*100000=+1").result)
    }

    @Test
    fun backspaceUpdatesThePreview() {
        assertEquals("=5", type("5+3<").result)
        assertNull(type("5<").result)
    }

    @Test
    fun divisionByZeroShowsErrorAndTypingCanContinue() {
        assertEquals("Error", type("5/0").result)
        assertEquals("=10", type("5/0.5").result)
    }

    @Test
    fun digitAfterAFailedEqualsStartsOver() {
        val calculator = type("5/0=+")
        assertEquals("5/0", calculator.expression)
        calculator.press("7")
        assertEquals("7", calculator.expression)
        assertEquals("=7", calculator.result)
    }

    @Test
    fun clearKeepsTheResultAndAllClearRemovesIt() {
        val calculator = type("1+1")
        calculator.clear()
        assertEquals("", calculator.expression)
        assertEquals("=2", calculator.result)
        calculator.allClear()
        assertNull(calculator.result)
    }
}
