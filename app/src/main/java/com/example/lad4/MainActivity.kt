package com.example.lad4

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.android.material.textfield.TextInputEditText
import java.text.NumberFormat
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Khai báo nút bấm
        val calculateButton: Button = findViewById(R.id.calculate_button)

        // Lắng nghe sự kiện click
        calculateButton.setOnClickListener {
            calculateTip()
        }
    }

    private fun calculateTip() {
        // Lấy dữ liệu từ ô nhập số tiền
        val billInput = findViewById<TextInputEditText>(R.id.edit_text_bill_amount)
        val billAmount = billInput.text.toString().toDoubleOrNull()

        // Nếu ô nhập trống, hiển thị kết quả mặc định và thoát
        if (billAmount == null) {
            displayTip(0.0)
            return
        }

        // Lấy dữ liệu từ ô nhập phần trăm
        val percentInput = findViewById<TextInputEditText>(R.id.edit_text_tip_percentage)
        val tipPercent = percentInput.text.toString().toDoubleOrNull() ?: 0.0

        // Tính toán tiền tip ban đầu
        var tip = (tipPercent / 100) * billAmount

        // Kiểm tra xem người dùng có muốn làm tròn không
        val roundUpSwitch = findViewById<SwitchMaterial>(R.id.switch_round_up)
        if (roundUpSwitch.isChecked) {
            tip = ceil(tip)
        }

        // Hiển thị kết quả cuối cùng
        displayTip(tip)
    }

    private fun displayTip(tip: Double) {
        val formattedTip = NumberFormat.getCurrencyInstance().format(tip)
        val resultTextView = findViewById<TextView>(R.id.text_view_tip_result)
        resultTextView.text = "Tip Amount: $formattedTip"
    }
}