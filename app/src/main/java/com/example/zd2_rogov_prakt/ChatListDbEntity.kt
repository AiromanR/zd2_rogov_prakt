package com.example.zd2_rogov_prakt

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_list")
data class ChatListDbEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String
)
