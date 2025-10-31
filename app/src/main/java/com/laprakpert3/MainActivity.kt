package com.laprakpert3

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.laprakpert3.databinding.ActivityMainBinding



class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var jenisKelamin = ""
    private var tampilSetuju = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = isinama.text.toString()

                if (rdb1.isChecked) jenisKelamin = "Laki-laki"
                if (rdb2.isChecked) jenisKelamin = "Perempuan"

                tampilSetuju = checkAgree.isChecked

                val intent = Intent(this@MainActivity, HasilActivity::class.java)
                intent.putExtra(HasilActivity.DATA_NAMA, nama)
                intent.putExtra(HasilActivity.DATA_KELAMIN, jenisKelamin)
                intent.putExtra(HasilActivity.DATA_SETUJU, tampilSetuju)
                startActivity(intent)
            }
        }
    }
}
