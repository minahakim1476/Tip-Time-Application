package com.example.tiptime

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.example.tiptime.databinding.ActivityMainBinding
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar
import kotlin.math.floor

class MainActivity : AppCompatActivity() {

    private var total: Double = 0.0
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val scale = resources.displayMetrics.density
            val desiredPx = (16 * scale + 0.5f).toInt()
            v.setPadding(
                systemBars.left + desiredPx,
                systemBars.top + desiredPx,
                systemBars.right + desiredPx,
                systemBars.bottom + desiredPx
            )
            insets
        }

        total = savedInstanceState?.getDouble("total") ?: 0.0
        binding.resultTv.text = "$%.2f".format(total)

        binding.calculateButton.setOnClickListener {
            if(binding.serviceEt.text!!.isEmpty() || binding.serviceEt.text!!.isBlank())
                Toast.makeText(this@MainActivity, "Must Insert Number", Toast.LENGTH_SHORT).show()
            else{
                val cost = binding.serviceEt.text.toString().toDouble()
                val checkRB = binding.radioGroup.checkedRadioButtonId
                val tip = when (checkRB) {
                    R.id.amazing_rb -> 0.2
                    R.id.good_rb -> 0.18
                    else -> 0.15
                }

                if (binding.okRb.isChecked)
                    binding.memeIV.isVisible = true
                else
                    binding.memeIV.isVisible = false

                total = cost * tip

                if (binding.roundTipSwitch.isChecked)
                    total = floor(total)

                binding.resultTv.text = "$%.2f".format(total)

                Snackbar
                    .make(binding.root , "Restore Default Settings" , BaseTransientBottomBar.LENGTH_INDEFINITE)
                    .setAction("Reset"){
                        binding.apply {
                            serviceEt.text?.clear()
                            amazingRb.isChecked = true
                            roundTipSwitch.isChecked = true
                            memeIV.isVisible = false
                            resultTv.text = "Tip Time"
                            total = 0.0
                        }
                    }
                    .show()
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putDouble("total", total)
    }
}