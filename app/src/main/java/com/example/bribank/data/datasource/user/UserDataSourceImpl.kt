package com.example.bribank.data.datasource.user

import com.example.bribank.data.datasource.remoteConfig.RemoteConfigDataSource
import com.example.bribank.data.local.BribankDatabase
import com.example.bribank.data.remote.DynamicRetrofit
import com.example.bribank.data.remote.RemoteConfigApi
import com.example.bribank.data.remote.UserApi
import com.example.bribank.data.remote.request.LoginRequest
import com.example.bribank.data.remote.request.RemoteConfigRequest
import com.example.bribank.data.remote.response.EmptyResponseDto
import com.example.bribank.data.remote.response.LoginResponse
import retrofit2.Response
import javax.inject.Inject

class UserDataSourceImpl @Inject constructor(
    private val dynRetrofit: DynamicRetrofit,
    private val bribankdb: BribankDatabase): UserDataSource {

    override suspend fun login(loginRequest: LoginRequest): Response<LoginResponse> {
        val api = dynRetrofit.create<UserApi>()   // build from current DB host/port
        return api.login(loginRequest);
    }

}