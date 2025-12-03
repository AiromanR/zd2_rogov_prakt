package com.example.zd2_rogov_prakt

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View

class MainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_screen)
    }
    fun ToChatList(view: View) {
        intent = Intent(this, ChatListActivity::class.java)
        startActivity(intent)
    }
    fun ToMovies(view: View) {
        intent = Intent(this, MoviesScreenActivity::class.java)
        startActivity(intent)
    }
}