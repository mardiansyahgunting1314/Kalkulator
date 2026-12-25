package com.arboy.kalkulator

import net.objecthunter.exp4j.ExpressionBuilder
import java.math.BigDecimal
import java.math.MathContext

/**
 * Menyimpan hitungan yang sedang diketik dan menghitung hasilnya.
 * Sengaja tidak bergantung pada Android supaya mudah dites.
 */
class CalculatorEngine(expression: String = "", private var justEvaluated: Boolean = false) {

    var expression: String = expression
        private set

    /** True jika hitungan terakhir gagal karena membagi dengan nol. */
    var dividedByZero = false
        private set

    val isResult: Boolean
        get() = justEvaluated

    fun digit(digit: Char) {
        startOverAfterResult()
        // "0" di depan angka diganti, supaya tidak menjadi "05".
        if (currentNumber() == "0") expression = expression.dropLast(1)
        expression += digit
    }

    fun dot() {
        startOverAfterResult()
        val number = currentNumber()
        if ('.' in number) return
        expression += if (number.isEmpty()) "0." else "."
    }

    fun operator(operator: Char) {
        justEvaluated = false
        if (expression.isEmpty() || expression == MINUS.toString()) {
            // Minus boleh di awal untuk angka negatif.
            if (operator == MINUS) expression = MINUS.toString()
            return
        }
        // Operator yang ditekan terakhir menggantikan operator sebelumnya.
        expression = expression.trimEnd('.', *OPERATORS) + operator
    }

    fun backspace() {
        justEvaluated = false
        expression = expression.dropLast(1)
    }

    fun clear() {
        justEvaluated = false
        expression = ""
    }

    /** Hasil sementara, atau null jika belum ada yang bisa dihitung. */
    fun preview(): String? {
        if (complete().drop(1).none { it in OPERATORS }) return null
        return evaluate()
    }

    /** Mengganti hitungan dengan hasilnya. False jika hitungan tidak valid. */
    fun equal(): Boolean {
        if (expression.isEmpty()) return true
        val result = evaluate() ?: return false
        expression = result
        justEvaluated = true
        return true
    }

    private fun evaluate(): String? {
        dividedByZero = false
        val source = complete()
            .replace('×', '*')
            .replace('÷', '/')
            .replace(MINUS, '-')
        return try {
            format(ExpressionBuilder(source).build().evaluate())
        } catch (e: ArithmeticException) {
            dividedByZero = true
            null
        } catch (e: IllegalArgumentException) {
            null
        }
    }

    private fun format(value: Double): String? {
        if (value.isNaN() || value.isInfinite()) return null
        if (value == 0.0) return "0"
        // 12 angka penting menghilangkan sisa pembulatan seperti 0.30000000000000004.
        val rounded = BigDecimal(value).round(MathContext(12)).stripTrailingZeros()
        val tooLong = rounded.precision() - rounded.scale() > 15 || rounded.scale() > 15
        val text = if (tooLong) rounded.toString().replace("E+", "E") else rounded.toPlainString()
        return text.replace('-', MINUS)
    }

    private fun startOverAfterResult() {
        if (justEvaluated) clear()
    }

    /** Operator di ujung diabaikan, jadi "5+" dihitung sebagai "5". */
    private fun complete() = expression.trimEnd(*OPERATORS)

    private fun currentNumber() = expression.takeLastWhile { it !in OPERATORS }

    companion object {
        const val MINUS = '−'
        private val OPERATORS = charArrayOf('+', MINUS, '×', '÷', '%')
    }
}
