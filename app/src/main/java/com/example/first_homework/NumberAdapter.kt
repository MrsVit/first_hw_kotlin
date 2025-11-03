package com.example.first_homework


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.first_homework.R

class NumberAdapter(private val numbers: MutableList<Int>) :
    RecyclerView.Adapter<NumberAdapter.NumberViewHolder>() {

    fun addItem() {
        numbers.add(numbers.size)
        notifyItemInserted(numbers.size - 1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NumberViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_number, parent, false)
        return NumberViewHolder(view)
    }

    override fun onBindViewHolder(holder: NumberViewHolder, position: Int) {
        val number = numbers[position]
        holder.bind(number)
    }

    override fun getItemCount() = numbers.size

    class NumberViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val textView: TextView = itemView.findViewById(R.id.textView)

        fun bind(number: Int) {
            textView.text = (number + 1).toString() // от 1
            val color = if (number % 2 == 0) R.color.red else R.color.blue
            textView.setBackgroundResource(color)
        }
    }
}