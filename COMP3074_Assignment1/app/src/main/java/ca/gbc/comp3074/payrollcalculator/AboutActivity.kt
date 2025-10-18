package ca.gbc.comp3074.payrollcalculator

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        if (getSupportActionBar() != null) {
            getSupportActionBar()!!.setDisplayHomeAsUpEnabled(true)
        }

        val studentNameTextView = findViewById<TextView?>(R.id.student_name)
        val studentIdTextView = findViewById<TextView?>(R.id.student_id)
        studentNameTextView!!.setText("Khachaturyan Tigran")
        studentIdTextView!!.setText("101498001")
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}