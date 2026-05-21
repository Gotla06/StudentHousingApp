package com.example.studenthousingapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studenthousingapp.adapter.HouseAdapter
import com.example.studenthousingapp.data.House
import com.example.studenthousingapp.utils.NotificationHelper
import com.google.firebase.database.*

class HomeActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var btnFilter: ImageButton
    private lateinit var btnChat: ImageButton

    private lateinit var adapter: HouseAdapter
    private var houseList = mutableListOf<House>()
    private var filteredList = mutableListOf<House>()

    private val database = FirebaseDatabase.getInstance().reference

    private val filterLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val maxPrice = result.data?.getStringExtra("maxPrice")
            val location = result.data?.getStringExtra("location")
            applySmartFilter(maxPrice, location)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        recyclerView = findViewById(R.id.recyclerView)
        etSearch = findViewById(R.id.etSearch)
        btnFilter = findViewById(R.id.btnFilter)
        btnChat = findViewById(R.id.btnChat)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = HouseAdapter(this, filteredList)
        recyclerView.adapter = adapter

        loadHousesFromFirebase()

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                searchFilter(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        btnChat.setOnClickListener {
            startActivity(Intent(this, ChatActivity::class.java))
        }

        btnFilter.setOnClickListener {
            filterLauncher.launch(Intent(this, FilterActivity::class.java))
        }
    }

    private fun searchFilter(text: String) {
        filteredList.clear()
        if (text.isEmpty()) {
            filteredList.addAll(houseList)
        } else {
            for (item in houseList) {
                if (item.location.lowercase().contains(text.lowercase()) || 
                    item.title.lowercase().contains(text.lowercase())) {
                    filteredList.add(item)
                }
            }
        }
        adapter.notifyDataSetChanged()
    }

    private fun applySmartFilter(maxPriceStr: String?, location: String?) {
        val maxPrice = maxPriceStr?.toIntOrNull() ?: Int.MAX_VALUE
        filteredList.clear()
        
        for (item in houseList) {
            val priceMatch = item.price <= maxPrice
            val locationMatch = location == "All Locations" || item.location == location
            if (priceMatch && locationMatch) {
                filteredList.add(item)
            }
        }
        adapter.notifyDataSetChanged()
        
        if (filteredList.isNotEmpty()) {
            NotificationHelper.showNotification(this, "New Match Found!", "We found ${filteredList.size} houses matching your preferences.")
        }
    }

    private fun loadHousesFromFirebase() {
        database.child("houses").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (!snapshot.exists()) {
                    generate50Houses()
                } else {
                    houseList.clear()
                    for (child in snapshot.children) {
                        val house = child.getValue(House::class.java)
                        if (house != null) {
                            houseList.add(house)
                        }
                    }
                    filteredList.clear()
                    filteredList.addAll(houseList)
                    adapter.notifyDataSetChanged()
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@HomeActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun generate50Houses() {
        val locations = listOf("Gaborone West", "Block 6", "Tlokweng", "Phakalane", "Broadhurst", "Phase 2", "Mogoditshane")
        val types = listOf("Apartment", "Single Room", "Cottage", "Studio", "Shared House")
        val images = listOf(
            "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688",
            "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267",
            "https://images.unsplash.com/photo-1568605114967-8130f3a36994",
            "https://images.unsplash.com/photo-1494526585095-c41746248156",
            "https://images.unsplash.com/photo-1449844908441-8829872d2607"
        )

        for (i in 1..50) {
            val id = "house$i"
            val house = House(
                id = id,
                title = "Listing #$i - ${types.random()}",
                price = (1500..5000).random(),
                location = locations.random(),
                type = types.random(),
                amenities = "- WiFi\n- Parking\n- 24/7 Security",
                availability = "0${(1..9).random()} June 2026",
                deposit = (500..1500).random(),
                imageUrl = images.random(),
                reserved = false,
                providerId = "landlord123"
            )
            database.child("houses").child(id).setValue(house)
        }
    }
}