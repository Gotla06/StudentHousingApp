package com.example.studenthousingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.studenthousingapp.data.House
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class PaymentActivity : AppCompatActivity() {
    private val database = FirebaseDatabase.getInstance().reference
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val house = intent.getParcelableExtra<House>("house") ?: return

        val tvHouseName = findViewById<TextView>(R.id.tvPaymentHouseName)
        val tvAmount = findViewById<TextView>(R.id.tvPaymentAmount)
        val etCard = findViewById<EditText>(R.id.etCardNumber)
        val btnPay = findViewById<Button>(R.id.btnPayNow)

        tvHouseName.text = "House: ${house.title}"
        tvAmount.text = "Amount: BWP ${house.deposit}"

        btnPay.setOnClickListener {
            if (etCard.text.length < 16) {
                Toast.makeText(this, "Enter valid card details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val receipt = "REF" + System.currentTimeMillis()
            val userId = auth.currentUser?.uid ?: "anonymous"

            val reservation = mapOf(
                "houseId" to house.id,
                "userId" to userId,
                "receipt" to receipt,
                "amount" to house.deposit,
                "timestamp" to System.currentTimeMillis()
            )

            // Save reservation and mark house as reserved
            database.child("reservations").child(receipt).setValue(reservation)
            database.child("houses").child(house.id).child("reserved").setValue(true)

            val intent = Intent(this, ReceiptActivity::class.java)
            intent.putExtra("receipt", receipt)
            intent.putExtra("houseTitle", house.title)
            startActivity(intent)
            finish()
        }
    }
}