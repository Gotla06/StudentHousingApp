package com.example.studenthousingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class FilterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_filter)

        val etPrice = findViewById<EditText>(R.id.etFilterPrice)
        val spnLocation = findViewById<Spinner>(R.id.spnFilterLocation)
        val btnApply = findViewById<Button>(R.id.btnApplyFilter)

        btnApply.setOnClickListener {
            val intent = Intent()
            intent.putExtra("maxPrice", etPrice.text.toString())
            intent.putExtra("location", spnLocation.selectedItem.toString())
            setResult(RESULT_OK, intent)
            finish()
        }
    }
}