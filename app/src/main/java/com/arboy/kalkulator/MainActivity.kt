package com.arboy.kalkulator

import android.content.Intent
import android.os.Bundle
import android.util.TypedValue
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.arboy.kalkulator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var engine = CalculatorEngine()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState != null) {
            engine = CalculatorEngine(
                savedInstanceState.getString(KEY_EXPRESSION).orEmpty(),
                savedInstanceState.getBoolean(KEY_IS_RESULT)
            )
        } else if (!IntroActivity.isSeen(this)) {
            startActivity(Intent(this, IntroActivity::class.java))
        }

        binding.toolbar.btnInfo.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_EXPRESSION, engine.expression)
        outState.putBoolean(KEY_IS_RESULT, engine.isResult)
    }

    fun onDigitClick(view: View) {
        engine.digit((view as Button).text.first())
        render()
    }

    fun onDotClick(view: View) {
        engine.dot()
        render()
    }

    fun onOperatorClick(view: View) {
        engine.operator((view as Button).text.first())
        render()
    }

    fun onBackClick(view: View) {
        engine.backspace()
        render()
    }

    fun onClearClick(view: View) {
        engine.clear()
        render()
    }

    fun onEqualClick(view: View) {
        when {
            engine.equal() -> render()
            engine.dividedByZero -> binding.display.resultTv.setText(R.string.error_divide_by_zero)
            else -> binding.display.resultTv.setText(R.string.error_message)
        }
    }

    private fun render() {
        binding.display.dataTv.text = engine.expression
        // Hitungan panjang dikecilkan, dan bisa digeser jika tetap tidak muat.
        val textSize = if (engine.expression.length > LONG_EXPRESSION) R.dimen.expression_text_long else R.dimen.expression_text
        binding.display.dataTv.setTextSize(TypedValue.COMPLEX_UNIT_PX, resources.getDimension(textSize))
        binding.display.resultTv.text = when {
            engine.expression.isEmpty() -> getString(R.string.empty_hint)
            else -> engine.preview()?.let { "= $it" }.orEmpty()
        }
        binding.display.dataScroll.post { binding.display.dataScroll.fullScroll(View.FOCUS_RIGHT) }
    }

    private companion object {
        const val LONG_EXPRESSION = 10
        const val KEY_EXPRESSION = "expression"
        const val KEY_IS_RESULT = "is_result"
    }
}
