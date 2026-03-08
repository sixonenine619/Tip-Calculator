package com.example.tippie

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tippie.databinding.ActivityMainBinding
import java.text.NumberFormat
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.calculateButton.setOnClickListener {
            calculateTip()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun calculateTip() {
        val costText = binding.costOfService.text.toString()
        val cost = costText.toDoubleOrNull()

        if (cost == null || cost == 0.0) {
            binding.tipResult.text = getString(R.string.invalid_input)
            return
        }

        val selected = binding.tipOptions.checkedRadioButtonId
        val tipPercentage = when (selected) {
            R.id.option_ten_percent -> 0.10
            R.id.option_seven_percent -> 0.07
            else -> 0.05
        }

        var tip = cost * tipPercentage
        val roundUp = binding.roundTip.isChecked
        if (roundUp) {
            tip = kotlin.math.ceil(tip)
        }

        val total = cost + tip
        val currencyTip = NumberFormat.getCurrencyInstance().format(tip)
        val currencyTotal = NumberFormat.getCurrencyInstance().format(total)

        binding.tipResult.text = getString(
            R.string.tip_and_total,
            currencyTip,
            currencyTotal
        )
    }
}
