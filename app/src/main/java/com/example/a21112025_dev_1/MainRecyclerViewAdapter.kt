package com.example.a21112025_dev_1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.a21112025_dev_1.databinding.CompanyItemBinding

class MainRecyclerViewAdapter
    : ListAdapter<Company, MainRecyclerViewAdapter.CompanyViewHolder>(DiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CompanyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.company_item, parent, false)
        return CompanyViewHolder(view)
    }

    override fun onBindViewHolder(holder: CompanyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CompanyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val binding = CompanyItemBinding.bind(itemView)
        fun bind(item : Company) = with(binding){
            companyNameTV.text = item.companyName
            companyAddressTV.text = item.companyAddress
            companyFoundedYearTV.text = item.companyFoundedYear.toString()
            companySizeTV.text = item.companySize.toString()
        }
    }

    class DiffCallBack(): DiffUtil.ItemCallback<Company>(){
        override fun areItemsTheSame(oldItem: Company, newItem: Company): Boolean {
            return oldItem.companyName == newItem.companyName
        }

        override fun areContentsTheSame(oldItem: Company, newItem: Company): Boolean {
            return oldItem == newItem
        }
    }
}