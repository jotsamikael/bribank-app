package com.example.bribank.data.datasource.user

import com.example.bribank.data.remote.request.LoginRequest
import com.example.bribank.data.remote.request.RemoteConfigRequest
import com.example.bribank.data.remote.response.EmptyResponseDto
import com.example.bribank.data.remote.response.LoginResponse
import retrofit2.Response

/**
 * @author JOTSA MIKAEL
 * Interface that defines the functions associated
 */
interface UserDataSource {

    //login
    suspend fun login(loginRequest: LoginRequest): Response<LoginResponse>

}