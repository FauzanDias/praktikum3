package com.khairi.post3

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.khairi.post3.ResultActivity.Companion.DATA_EMAIL
import com.khairi.post3.ResultActivity.Companion.DATA_KELAMIN
import com.khairi.post3.ResultActivity.Companion.DATA_NAMA
import com.khairi.post3.ResultActivity.Companion.DATA_PASS
import com.khairi.post3.ResultActivity.Companion.DATA_PASS2
import com.khairi.post3.ResultActivity.Companion.DATA_UMUR
import com.khairi.post3.ResultActivity.Companion.DATA_USER
import com.khairi.post3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var jeniskelamin = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = nama.text.toString()
                val username = username.text.toString()
                val umur = umur.text.toString()
                val email = email.text.toString()
                val password = inputpass.text.toString()
                val password2 = inputpass2.text.toString()
                if (rdb1.isChecked) {
                    jeniskelamin = "Laki-laki"
                } else if (rdb2.isChecked) {
                    jeniskelamin = "Perempuan"
                }
                if (password != password2) {
                    inputpass2.error = "Password tidak sama"
                    return@setOnClickListener
                }
                if (nama.isEmpty() || username.isEmpty() || umur.isEmpty() ||
                    email.isEmpty() || password.isEmpty() || password2.isEmpty())
                {
                    btnSubmit.error = "Harap Isi Semua Formulir"
                    return@setOnClickListener
                }

                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                    .putExtra(DATA_NAMA, nama)
                    .putExtra(DATA_USER, username)
                    .putExtra(DATA_UMUR, umur)
                    .putExtra(DATA_EMAIL, email)
                    .putExtra(DATA_PASS, password)
                    .putExtra(DATA_PASS2, password2)
                    .putExtra(DATA_KELAMIN, jeniskelamin)
                startActivity(intent)
            }
        }
    }
}
