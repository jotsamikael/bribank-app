package com.example.bribank.data.repository

import com.example.bribank.data.datasource.user.UserDataSource
import com.example.bribank.data.remote.request.LoginRequest
import com.example.bribank.data.remote.response.LoginResponse
import com.example.utilities.ResourceState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * @author JOTSA MIKAEL
 * This class provides api and database functions related to users
 * to viewModels
 */
class UserRepository @Inject
constructor(private val userDataSource: UserDataSource) {

    //login
    suspend fun login(loginRequest: LoginRequest): Flow<ResourceState<LoginResponse>> {
        return flow{
            emit(ResourceState.Loading())
            val response = userDataSource.login(loginRequest)

            if(response.isSuccessful && response.body() != null){
                emit(ResourceState.Success(response.body()!!))

            } else{
                emit(ResourceState.Error("Error connecting to server"))
            }
        }.catch { e->
            emit(ResourceState.Error(e?.localizedMessage?:"Some error in flow"))
        }
    }
}