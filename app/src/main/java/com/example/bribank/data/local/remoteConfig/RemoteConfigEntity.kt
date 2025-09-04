package com.example.bribank.data.local.remoteConfig

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Upsert

/**
 * @author JOTSA MIKAEL
 * Represents the remote config table that will be stored in db
 */
@Entity
data class RemoteConfigEntity(
    @PrimaryKey
    val id: Int = 1,
    val serverIp: String,
    val serverPort: Int,
    val securityKey: String,
    val deviceSerialNumber: String,
)