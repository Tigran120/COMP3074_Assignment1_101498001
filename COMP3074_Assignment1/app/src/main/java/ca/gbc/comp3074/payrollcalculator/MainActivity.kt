package ca.gbc.comp3074.payrollcalculator

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private var hoursWorkedEditText: EditText? = null
    private var hourlyRateEditText: EditText? = null
    private var taxRateEditText: EditText? = null
    private var payTextView: TextView? = null
    private var overtimePayTextView: TextView? = null
    private var totalPayTextView: TextView? = null
    private var taxTextView: TextView? = null
    private var calculateButton: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        hoursWorkedEditText = findViewById(R.id.hours_worked)
        hourlyRateEditText = findViewById(R.id.hourly_rate)
        taxRateEditText = findViewById(R.id.tax_rate)
        payTextView = findViewById(R.id.pay_result)
        overtimePayTextView = findViewById(R.id.overtime_pay_result)
        totalPayTextView = findViewById(R.id.total_pay_result)
        taxTextView = findViewById(R.id.tax_result)
        calculateButton = findViewById(R.id.calculate_button)

        calculateButton!!.setOnClickListener { calculatePayroll() }
    }

    private fun calculatePayroll() {
        try {
            val hoursWorked = hoursWorkedEditText!!.getText().toString().toDouble()
            val hourlyRate = hourlyRateEditText!!.getText().toString().toDouble()
            val taxRate = taxRateEditText!!.getText().toString().toDouble()

            val pay: Double
            val overtimePay: Double
            val totalPay: Double
            val tax: Double

            if (hoursWorked <= 40) {
                pay = hoursWorked * hourlyRate
                overtimePay = 0.0
            } else {
                pay = 40 * hourlyRate
                overtimePay = (hoursWorked - 40) * hourlyRate * 1.5
            }

            totalPay = pay + overtimePay
            tax = pay * taxRate

            displayResults(pay, overtimePay, totalPay, tax)
        } catch (e: NumberFormatException) {
            clearResults()
        }
    }

    private fun displayResults(pay: Double, overtimePay: Double, totalPay: Double, tax: Double) {
        payTextView!!.setText(String.format(Locale.getDefault(), "$%.2f", pay))
        overtimePayTextView!!.setText(String.format(Locale.getDefault(), "$%.2f", overtimePay))
        totalPayTextView!!.setText(String.format(Locale.getDefault(), "$%.2f", totalPay))
        taxTextView!!.setText(String.format(Locale.getDefault(), "$%.2f", tax))
    }

    private fun clearResults() {
        payTextView!!.setText("")
        overtimePayTextView!!.setText("")
        totalPayTextView!!.setText("")
        taxTextView!!.setText("")
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        getMenuInflater().inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.getItemId() == R.id.action_about) {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}