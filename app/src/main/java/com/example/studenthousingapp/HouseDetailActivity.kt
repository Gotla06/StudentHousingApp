package com.example.studenthousingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.studenthousingapp.data.House

class HouseDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_house_detail)

        val house = intent.getParcelableExtra<House>("house") ?: return

        val ivImage = findViewById<ImageView>(R.id.ivDetailImage)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvPrice = findViewById<TextView>(R.id.tvDetailPrice)
        val tvLocation = findViewById<TextView>(R.id.tvDetailLocation)
        val tvAmenities = findViewById<TextView>(R.id.tvDetailAmenities)
        val tvAvailability = findViewById<TextView>(R.id.tvDetailAvailability)
        val tvDeposit = findViewById<TextView>(R.id.tvDetailDeposit)
        val btnReserve = findViewById<Button>(R.id.btnReserveNow)
        val btnChat = findViewById<Button>(R.id.btnChatLandlord)

        tvTitle.text = house.title
        tvPrice.text = "Price: BWP ${house.price}"
        tvLocation.text = "Location: ${house.location}"
        tvAmenities.text = house.amenities
        tvAvailability.text = "Available: ${house.availability}"
        tvDeposit.text = "BWP ${house.deposit}"

        Glide.with(this).load(house.imageUrl).into(ivImage)

        if (house.reserved) {
            btnReserve.text = "RESERVED"
            btnReserve.isEnabled = false
        }

        btnReserve.setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("house", house)
            startActivity(intent)
        }

        btnChat.setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("houseId", house.id)
            intent.putExtra("landlordId", house.providerId)
            startActivity(intent)
        }
    }
}