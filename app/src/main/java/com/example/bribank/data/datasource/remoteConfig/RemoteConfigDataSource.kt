package com.example.bribank.data.datasource.remoteConfig

import com.example.bribank.data.local.remoteConfig.RemoteConfigEntity
import com.example.bribank.data.remote.request.RemoteConfigRequest
import com.example.bribank.data.remote.response.EmptyResponseDto
import retrofit2.Response

/**
 * @author JOTSA MIKAEL
 * Interface that defines the functions associated
 */
interface RemoteConfigDataSource {

    /*suspend fun postRemoteConfigDataSource(remoteConfigRequest: RemoteConfigRequest): Response<EmptyResponseDto>*/
    suspend fun insertRemoteConfigToDB(remoteConfigEntity: RemoteConfigEntity)
    suspend fun getRemoteConfigFromDB(): RemoteConfigEntity
}