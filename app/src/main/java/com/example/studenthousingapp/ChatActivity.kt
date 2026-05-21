package com.example.studenthousingapp

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studenthousingapp.data.Message
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class ChatActivity : AppCompatActivity() {

    private lateinit var rvMessages: RecyclerView
    private lateinit var etMessage: EditText
    private lateinit var btnSend: ImageButton

    private lateinit var database: DatabaseReference
    private lateinit var auth: FirebaseAuth

    private val messages = mutableListOf<Message>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        auth = FirebaseAuth.getInstance()
        val houseId = intent.getStringExtra("houseId") ?: "general"
        database = FirebaseDatabase.getInstance().reference.child("chats").child(houseId)

        rvMessages = findViewById(R.id.rvMessages)
        etMessage = findViewById(R.id.etMessage)
        btnSend = findViewById(R.id.btnSend)

        rvMessages.layoutManager = LinearLayoutManager(this)
        
        // Simple Adapter for demo
        val adapter = object : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
            override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): RecyclerView.ViewHolder {
                val tv = android.widget.TextView(this@ChatActivity)
                tv.setPadding(16, 16, 16, 16)
                return object : RecyclerView.ViewHolder(tv) {}
            }
            override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
                (holder.itemView as android.widget.TextView).text = 
                    "${messages[position].senderId.take(5)}: ${messages[position].text}"
            }
            override fun getItemCount(): Int = messages.size
        }
        rvMessages.adapter = adapter

        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                messages.clear()
                for (child in snapshot.children) {
                    val msg = child.getValue(Message::class.java)
                    if (msg != null) messages.add(msg)
                }
                adapter.notifyDataSetChanged()
                if (messages.isNotEmpty()) rvMessages.scrollToPosition(messages.size - 1)
            }
            override fun onCancelled(error: DatabaseError) {}
        })

        btnSend.setOnClickListener {
            val text = etMessage.text.toString()
            if (text.isNotEmpty()) {
                val msg = Message(auth.currentUser?.uid ?: "anon", text, System.currentTimeMillis())
                database.push().setValue(msg)
                etMessage.text.clear()
            }
        }
    }
}