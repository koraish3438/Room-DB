package com.example.roomdb.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.roomdb.data.PersonModel
import com.example.roomdb.databinding.ActivityNoteBinding

class PersonItemActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoteBinding
    private val personViewModel: PersonViewModel by viewModels()
    private var personId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // get values from intent
        personId = intent.getIntExtra("personId", -1).takeIf { it != -1 }
        binding.etName.setText(intent.getStringExtra("personName"))
        binding.etEmail.setText(intent.getStringExtra("personEmail"))

        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()

            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val person = if (personId != null) {
                PersonModel(id = personId!!, name = name, email = email)
            } else {
                PersonModel(name = name, email = email)
            }

            if (personId != null) personViewModel.update(person)
            else personViewModel.insert(person)

            finish()
        }
    }
}
