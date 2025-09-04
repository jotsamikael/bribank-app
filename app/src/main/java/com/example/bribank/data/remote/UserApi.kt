package com.example.bribank.data.remote

import com.example.bribank.data.remote.request.LoginRequest
import com.example.bribank.data.remote.response.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
/**
 * @author JOTSA MIKAEL
 * Handles interaction between user data and server e.g authentication
 */
interface UserApi {
    @POST("auth/login")
    suspend fun login(@Body req: LoginRequest): Response<LoginResponse>
}
