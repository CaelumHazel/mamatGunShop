package com.example.mamatgunshop

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mamatgunshop.model.model_banner
import com.example.mamatgunshop.model.model_category
import com.example.mamatgunshop.model.model_product
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class vm(): ViewModel(){
    private val _model_banner = MutableLiveData<List<model_banner>>()
    private val _model_category = MutableLiveData<MutableList<model_category>>()
    private val _popular = MutableLiveData<MutableList<model_product>>()
    val banners: LiveData<List<model_banner>> = _model_banner
    val product: LiveData<MutableList<model_category>> = _model_category
    val popular: LiveData<MutableList<model_product>> = _popular

    fun getBanner(){
        val firebase = FirebaseDatabase.getInstance("https://counterskin-1b6a5-default-rtdb.firebaseio.com/").getReference("Banner")
        firebase.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<model_banner>()
                for(snap in snapshot.children){
                    val ban = snap.getValue(model_banner::class.java)
                    if (ban != null)
                        list.add(ban)
                }
                _model_banner.value = list
            }
            override fun onCancelled(error: DatabaseError) {
            }
        })
    }

    fun getBrand(){
        val firebase = FirebaseDatabase.getInstance("https://counterskin-1b6a5-default-rtdb.firebaseio.com/").getReference("Category")
        firebase.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<model_category>()
                for(snap in snapshot.children){
                    val cat = snap.getValue(model_category::class.java)
                    if (cat != null)
                        list.add(cat)
                }
                _model_category.value = list
            }
            override fun onCancelled(error: DatabaseError) {
            }
        })
    }

    fun getPopuler(){
        val firebase = FirebaseDatabase.getInstance("https://counterskin-1b6a5-default-rtdb.firebaseio.com/").getReference("Items")
        firebase.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<model_product>()
                for(snap in snapshot.children){
                    val product = snap.getValue(model_product::class.java)
                    if (product != null)
                        list.add(product)
                }
                _popular.value = list
            }
            override fun onCancelled(error: DatabaseError) {
            }
        })
    }
}
