package com.khaled.lets_try

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.khaled.lets_try.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater) // link or inflate the binding class with the main activity
        setContentView(binding.root)// the root is refering to the bigger (Parent) layout



        binding.signButton.setOnClickListener{

            val pass = binding.passwordEditText.text.toString()
            val pass2 = binding.passowrdConfirmationEditText.text.toString()
            val user_name = binding.userEditText.text.toString()

            if (pass.isEmpty() ||  pass2.isEmpty()){
                Toast.makeText(this, "the password or the confirmation password is empty", Toast.LENGTH_LONG).show()
            }
            else if(user_name.isEmpty()){
                Toast.makeText(this, "Enter your batman user", Toast.LENGTH_SHORT).show() }

            else if (pass == pass2){
                Toast.makeText(this, "signing up", Toast.LENGTH_LONG).show() }

            else {
                Toast.makeText(this, "the confirmation password is wrong", Toast.LENGTH_LONG).show() }
        }

        binding.facebookLog.setOnClickListener{
            Toast.makeText(this, "Signing up with FaceBook", Toast.LENGTH_SHORT).show()
        }
        binding.googleLog.setOnClickListener{
            Toast.makeText(this, "Signing up with Google", Toast.LENGTH_SHORT).show()
        }
        binding.linkedinLog.setOnClickListener{
            Toast.makeText(this, "Signing up with Linked In", Toast.LENGTH_SHORT).show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
}