package com.example.bribank.data.mapper

import com.example.bribank.data.local.remoteConfig.RemoteConfigEntity
import com.example.bribank.domain.model.RemoteConfig

fun RemoteConfigEntity.toRemoteConfig(): RemoteConfig {
 return RemoteConfig(
  serverIp = serverIp,
  serverPort = serverPort.toString(),
  securityKey = securityKey,
  deviceSerialNumber = deviceSerialNumber
 )
}