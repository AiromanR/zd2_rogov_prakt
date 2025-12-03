package com.example.zd2_rogov_prakt

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast

class SignInScreenActivity : AppCompatActivity() {
    lateinit var email:EditText
    lateinit var password:EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in_screen)

        email = findViewById(R.id.email)
        password = findViewById(R.id.password)
    }

    fun Login(view: View) {
        if (email.text.isNotEmpty()&& password.text.isNotEmpty()&&password.text.length > 7){
            intent = Intent(this, MainScreenActivity::class.java)
            startActivity(intent)
        }
        else{
            Toast.makeText(this, "Введите пароль и почту!", Toast.LENGTH_SHORT).show()
        }
    }
}