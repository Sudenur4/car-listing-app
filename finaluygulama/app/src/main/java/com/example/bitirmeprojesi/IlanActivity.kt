package com.example.finaluygulama

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.finaluygulama.adapter.IlanAdapter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class IlanActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: IlanAdapter
    private lateinit var auth: FirebaseAuth

    private val db = FirebaseFirestore.getInstance()
    private val paylasimListesi = ArrayList<HashMap<String, String?>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ilan)

        auth = FirebaseAuth.getInstance()

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = IlanAdapter(paylasimListesi)
        recyclerView.adapter = adapter

        firebaseVerileriAl()
    }

    private fun firebaseVerileriAl() {
        db.collection("GönderiBilgileri")
            .addSnapshotListener { snapshot, _ ->

                paylasimListesi.clear()

                snapshot?.documents?.forEach { doc ->
                    val map = hashMapOf(
                        "Email" to doc.getString("Email"),
                        "Başlık" to doc.getString("Başlık"),
                        "Marka" to doc.getString("Marka"),
                        "Model" to doc.getString("Model"),
                        "Fiyat" to doc.getString("Fiyat")
                    )
                    paylasimListesi.add(map)
                }
                adapter.notifyDataSetChanged()
            }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_ilan, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menu_cikis -> {
                auth.signOut()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
            R.id.menu_gonderi_ekle -> {
                startActivity(Intent(this, GonderiEkle::class.java))
            }
        }
        return super.onOptionsItemSelected(item)
    }
}
