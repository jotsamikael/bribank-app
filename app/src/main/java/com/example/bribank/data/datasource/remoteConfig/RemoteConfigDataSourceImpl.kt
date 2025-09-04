package com.example.bribank.data.datasource.remoteConfig

import com.example.bribank.data.local.BribankDatabase
import com.example.bribank.data.local.remoteConfig.RemoteConfigEntity
import com.example.bribank.data.remote.DynamicRetrofit
import com.example.bribank.data.remote.RemoteConfigApi
import com.example.bribank.data.remote.request.RemoteConfigRequest
import com.example.bribank.data.remote.response.EmptyResponseDto
import retrofit2.Response
import javax.inject.Inject

/**
 * @author JOTSA MIKAEL
 * Implements functions of RemoteConfigDataSource interface
 */
class RemoteConfigDataSourceImpl @Inject constructor(
    private val dynRetrofit: DynamicRetrofit,
    private val remoteConfigDatabase: BribankDatabase
): RemoteConfigDataSource {
    /*override suspend fun postRemoteConfigDataSource(remoteConfigRequest: RemoteConfigRequest): Response<EmptyResponseDto> {
        val api = dynRetrofit.create<RemoteConfigApi>()   // build from current DB host/port

        return api.submitRemoteConfig(remoteConfigRequest);
    }*/

    override suspend fun insertRemoteConfigToDB(remoteConfigEntity: RemoteConfigEntity) {
        remoteConfigDatabase.remoteConfigDao().upsertRemoteConfig(remoteConfigEntity)
    }

    override suspend fun getRemoteConfigFromDB():RemoteConfigEntity {
        //get remote config by id, by default is 1
        return remoteConfigDatabase.remoteConfigDao().getRemoteConfigById(1)
    }
}