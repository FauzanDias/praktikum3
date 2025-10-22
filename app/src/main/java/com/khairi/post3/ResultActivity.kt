package com.khairi.post3

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.khairi.post3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USER)
        val umur = intent.getStringExtra(DATA_UMUR)
        val email = intent.getStringExtra(DATA_EMAIL)
        val pass = intent.getStringExtra(DATA_PASS)
        val pass2 = intent.getStringExtra(DATA_PASS2)
        val kelamin = intent.getStringExtra(DATA_KELAMIN)

        binding.apply {
            tampilNama.text = nama
            tampilUser.text = username
            tampilUmur.text = umur
            tampilEmail.text = email
//            tampilPass.text = pass
//            tampilPass.text = pass2
            tampilJenisKelamin.text = kelamin

        }
    }

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USER = "data_username"
        const val DATA_UMUR = "data_umur"
        const val DATA_EMAIL = "data_email"
        const val DATA_PASS = "data_pass"
        const val DATA_PASS2 = "data_pass2"
        const val DATA_KELAMIN = "data_kelamin"
    }
}