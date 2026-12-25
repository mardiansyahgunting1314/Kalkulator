package com.arboy.kalkulator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import com.arboy.kalkulator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val calculator = CalculatorEngine()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    fun onAllclearClick(view: View) {
        calculator.allClear()
        render()
    }

    fun onEqualClick(view: View) {
        calculator.evaluate()
        render()
    }

    fun onDigitClick(view: View) {
        val key = (view as Button).text.toString()
        if (key == ".") calculator.inputDot() else calculator.inputDigit(key)
        render()
    }

    fun onOperatorClick(view: View) {
        calculator.inputOperator((view as Button).text.toString())
        render()
    }

    fun onBackClick(view: View) {
        calculator.backspace()
        render()
    }

    fun onClearClick(view: View) {
        calculator.clear()
        render()
    }

    private fun render() {
        binding.dataTv.text = calculator.expression
        binding.resultTv.text = calculator.result.orEmpty()
        binding.resultTv.visibility = if (calculator.result == null) View.GONE else View.VISIBLE
    }
}
