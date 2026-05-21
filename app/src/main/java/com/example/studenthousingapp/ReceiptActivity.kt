package com.example.studenthousingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReceiptActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_receipt)

        val ref = intent.getStringExtra("receipt")
        val title = intent.getStringExtra("houseTitle")

        findViewById<TextView>(R.id.tvReceiptTitle).text = title
        findViewById<TextView>(R.id.tvReceiptRef).text = ref

        findViewById<Button>(R.id.btnBackHome).setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}