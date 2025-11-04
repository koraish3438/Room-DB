package com.example.roomdb.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.roomdb.data.PersonModel
import com.example.roomdb.databinding.PersonItemBinding

class PersonAdapter(private val listener: (PersonModel, String) -> Unit): RecyclerView.Adapter<PersonAdapter.PersonViewHolder>() {
    private var personList = mutableListOf<PersonModel>()

    inner class PersonViewHolder(val binding: PersonItemBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(person: PersonModel){
            with(binding) {
                tvName.text = person.name
                tvEmail.text = person.email

                ivEdit.setOnClickListener{ listener(person, "edit") }
                ivDelete.setOnClickListener{ listener(person, "delete") }
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonViewHolder {
        val binding = PersonItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PersonViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PersonViewHolder, position: Int) {
        holder.bind(personList[position])
    }

    override fun getItemCount(): Int = personList.size

    fun setData(newList: List<PersonModel>) {
        personList.clear()
        personList.addAll(newList)
        notifyDataSetChanged()
    }

}