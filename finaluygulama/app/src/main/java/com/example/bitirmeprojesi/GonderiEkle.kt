package com.example.finaluygulama

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class GonderiEkle : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private val db = FirebaseFirestore.getInstance()
    private var secilenGorsel: Uri? = null

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) openGallery()
            else Toast.makeText(this, "İzin verilmedi", Toast.LENGTH_SHORT).show()
        }

    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                secilenGorsel = result.data?.data
                findViewById<ImageView>(R.id.imageView2).setImageURI(secilenGorsel)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gonderi_ekle)

        auth = FirebaseAuth.getInstance()

        findViewById<ImageView>(R.id.imageView2).setOnClickListener {
            gorselEkle(it)
        }

        findViewById<Button>(R.id.button2).setOnClickListener {
            paylas()
        }
    }

    fun gorselEkle(view: View) {
        val permission = if (Build.VERSION.SDK_INT >= 33)
            Manifest.permission.READ_MEDIA_IMAGES
        else
            Manifest.permission.READ_EXTERNAL_STORAGE

        if (ContextCompat.checkSelfPermission(this, permission)
            == PackageManager.PERMISSION_GRANTED
        ) {
            openGallery()
        } else {
            permissionLauncher.launch(permission)
        }
    }

    private fun openGallery() {
        val intent = Intent(
            Intent.ACTION_PICK,
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        )
        galleryLauncher.launch(intent)
    }

    private fun paylas() {
        val baslik = findViewById<EditText>(R.id.baslık).text.toString()
        val marka = findViewById<EditText>(R.id.marka).text.toString()
        val model = findViewById<EditText>(R.id.model).text.toString()
        val fiyat = findViewById<EditText>(R.id.fiyat).text.toString()
        val email = auth.currentUser?.email ?: return

        val map = hashMapOf(
            "Email" to email,
            "Başlık" to baslik,
            "Marka" to marka,
            "Model" to model,
            "Fiyat" to fiyat
        )

        db.collection("GönderiBilgileri").add(map).addOnSuccessListener {
            startActivity(Intent(this, IlanActivity::class.java))
            finish()
        }.addOnFailureListener {
            Toast.makeText(this, it.localizedMessage, Toast.LENGTH_SHORT).show()
        }
    }
}
