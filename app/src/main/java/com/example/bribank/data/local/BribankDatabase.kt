package com.example.bribank.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.bribank.data.local.remoteConfig.RemoteConfigDao
import com.example.bribank.data.local.remoteConfig.RemoteConfigEntity
import com.example.bribank.data.local.remoteConfig.enrolment.EnrolmentDao
import com.example.bribank.data.local.remoteConfig.enrolment.EnrolmentEntity
import com.example.bribank.data.local.user.UserDao
import com.example.bribank.data.local.user.UserEntity

/**
 * @author JOTSA MIKAEL
 * Database definition
 */
@Database(
    entities = [RemoteConfigEntity::class, EnrolmentEntity::class, UserEntity::class],
    version = 4,
    exportSchema = false
)
abstract class BribankDatabase:RoomDatabase() {
    abstract fun remoteConfigDao(): RemoteConfigDao
    abstract fun enrolmentDao(): EnrolmentDao
    abstract fun userDao(): UserDao
}