package com.example.studenthousingapp.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.studenthousingapp.HouseDetailActivity
import com.example.studenthousingapp.R
import com.example.studenthousingapp.data.House

class HouseAdapter(
    private val context: Context,
    private val houseList: List<House>
) : RecyclerView.Adapter<HouseAdapter.HouseViewHolder>() {

    class HouseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.houseImage)
        val title: TextView = itemView.findViewById(R.id.txtTitle)
        val price: TextView = itemView.findViewById(R.id.txtPrice)
        val location: TextView = itemView.findViewById(R.id.txtLocation)
        val type: TextView = itemView.findViewById(R.id.txtType)
        val availability: TextView = itemView.findViewById(R.id.txtAvailability)
        val reserve: Button = itemView.findViewById(R.id.btnReserve)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HouseViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.house_item, parent, false)
        return HouseViewHolder(view)
    }

    override fun getItemCount(): Int = houseList.size

    override fun onBindViewHolder(holder: HouseViewHolder, position: Int) {
        val house = houseList[position]

        holder.title.text = house.title
        holder.price.text = "Price: BWP ${house.price}"
        holder.location.text = "Location: ${house.location}"
        holder.type.text = "Type: ${house.type}"
        holder.availability.text = "Available: ${house.availability}"

        Glide.with(context).load(house.imageUrl).into(holder.image)

        if (house.reserved) {
            holder.reserve.text = "Reserved"
            holder.reserve.isEnabled = false
        } else {
            holder.reserve.text = "Reserve"
            holder.reserve.isEnabled = true
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(context, HouseDetailActivity::class.java)
            intent.putExtra("house", house)
            context.startActivity(intent)
        }

        holder.reserve.setOnClickListener {
            val intent = Intent(context, HouseDetailActivity::class.java)
            intent.putExtra("house", house)
            context.startActivity(intent)
        }
    }
}