package com.example.finaluygulama

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()

        val mail = findViewById<EditText>(R.id.emailedittext)
        val sifre = findViewById<EditText>(R.id.şifreedittext)
        val kaydetButon = findViewById<Button>(R.id.kaydetbutton)
        val girisButon = findViewById<Button>(R.id.girişbuton)

        // Kayıt
        kaydetButon.setOnClickListener {
            auth.createUserWithEmailAndPassword(
                mail.text.toString(),
                sifre.text.toString()
            ).addOnSuccessListener {
                Toast.makeText(this, "Kayıt başarılı", Toast.LENGTH_SHORT).show()
            }.addOnFailureListener {
                Toast.makeText(this, it.localizedMessage, Toast.LENGTH_SHORT).show()
            }
        }

        // Giriş
        girisButon.setOnClickListener {
            auth.signInWithEmailAndPassword(
                mail.text.toString(),
                sifre.text.toString()
            ).addOnSuccessListener {
                startActivity(Intent(this, IlanActivity::class.java))
                finish()
            }.addOnFailureListener {
                Toast.makeText(this, it.localizedMessage, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
