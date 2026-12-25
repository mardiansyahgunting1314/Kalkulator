package com.arboy.kalkulator

import java.math.BigDecimal
import net.objecthunter.exp4j.ExpressionBuilder

/** State of the expression being typed and its result, without any Android dependency. */
class CalculatorEngine {

    /** The text on the input line. */
    var expression: String = ""
        private set

    /** The text on the result line, or null when the line is hidden. */
    var result: String? = null
        private set

    /** Set after "=" failed; the next digit then starts a new expression. */
    private var hasError = false

    fun inputDigit(digit: String) {
        startOverAfterError()
        expression += digit
        updateResult()
    }

    /** A number can hold only one decimal point. */
    fun inputDot() {
        startOverAfterError()
        if ('.' in currentNumber()) return
        expression += "."
        updateResult()
    }

    /** An operator is accepted only directly after a number. */
    fun inputOperator(operator: String) {
        if (hasError || !endsWithNumber()) return
        expression += operator
    }

    fun backspace() {
        hasError = false
        expression = expression.dropLast(1)
        updateResult()
    }

    /** Clears the input line and keeps the result line. */
    fun clear() {
        hasError = false
        expression = ""
    }

    fun allClear() {
        clear()
        result = null
    }

    /** Moves the value of the expression to the input line. Trailing operators are ignored. */
    fun evaluate() {
        if (hasError) return
        when (val evaluation = evaluationOf(expression)) {
            is Evaluation.Value -> {
                expression = evaluation.text
                result = "=" + evaluation.text
            }
            Evaluation.Error -> {
                result = ERROR
                hasError = true
            }
            Evaluation.Incomplete -> Unit
        }
    }

    private fun updateResult() {
        result = when (val evaluation = evaluationOf(expression)) {
            is Evaluation.Value -> "=" + evaluation.text
            Evaluation.Error -> ERROR
            Evaluation.Incomplete -> null
        }
    }

    private fun startOverAfterError() {
        if (!hasError) return
        hasError = false
        expression = ""
    }

    private fun currentNumber(): String = expression.takeLastWhile { it !in OPERATORS }

    private fun endsWithNumber(): Boolean = currentNumber().any { it.isDigit() }

    private fun evaluationOf(input: String): Evaluation {
        val complete = input.trimEnd { it in OPERATORS }
        if (complete.isEmpty()) return Evaluation.Incomplete
        return try {
            val value = ExpressionBuilder(complete).build().evaluate()
            if (value.isNaN() || value.isInfinite()) Evaluation.Error else Evaluation.Value(format(value))
        } catch (e: IllegalArgumentException) {
            Evaluation.Incomplete
        } catch (e: ArithmeticException) {
            Evaluation.Error
        }
    }

    /** Plain notation without a trailing ".0", so the text can be used as input again. */
    private fun format(value: Double): String =
        if (value == 0.0) "0" else BigDecimal.valueOf(value).stripTrailingZeros().toPlainString()

    private sealed class Evaluation {
        data class Value(val text: String) : Evaluation()
        object Error : Evaluation()
        object Incomplete : Evaluation()
    }

    private companion object {
        const val OPERATORS = "+-*/%"
        const val ERROR = "Error"
    }
}
