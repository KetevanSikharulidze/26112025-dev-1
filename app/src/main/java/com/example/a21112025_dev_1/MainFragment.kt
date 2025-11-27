package com.example.a21112025_dev_1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a21112025_dev_1.databinding.FragmentMainBinding
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database

class MainFragment : Fragment() {

    lateinit var binding: FragmentMainBinding

    private val db = Firebase.database.getReference("companies")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMainBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding){
        super.onViewCreated(view, savedInstanceState)

        uploadFun()
        rvInit()
    }

    private fun uploadFun() = with(binding){

        uploadBtn.setOnClickListener {
            val name = companyName.text.toString()
            val size = companySize.text.toString()
            val foundedYear = companyFoundedYear.text.toString()
            val address = companyAddress.text.toString()

            if (name.isNotEmpty() && size.isNotEmpty() && foundedYear.isNotEmpty() && address.isNotEmpty()) {
                val company = Company(
                    name,
                    size.toInt(),
                    foundedYear.toInt(),
                    address
                )

                db.child(name).setValue(company).addOnCompleteListener {
                    companyName.text.clear()
                    companySize.text.clear()
                    companyFoundedYear.text.clear()
                    companyAddress.text.clear()
                }.addOnFailureListener {
                    Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun rvInit() = with(binding){
        val adapter = MainRecyclerViewAdapter()
        companyRV.layoutManager = LinearLayoutManager(context)
        companyRV.adapter = adapter

        loadCompanies { allCompanies ->
            adapter.submitList(allCompanies)
        }
    }

    private fun loadCompanies(onComplete : (List<Company>) -> Unit) {
        db.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val companies = mutableListOf<Company>()
                for (companySnapshot in snapshot.children) {
                    val company = companySnapshot.getValue(Company::class.java)
                    if (company != null) {
                        companies.add(company)
                    }
                }
                onComplete(companies)
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, error.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    companion object {
        @JvmStatic
        fun newInstance() = MainFragment()
    }
}
