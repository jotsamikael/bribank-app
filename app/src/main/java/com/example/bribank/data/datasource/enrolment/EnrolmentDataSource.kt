package com.example.bribank.data.datasource.enrolment

import androidx.room.Query
import com.example.bribank.data.local.remoteConfig.enrolment.EnrolmentEntity
import com.example.bribank.data.remote.request.EnrolmentRequest
import com.example.bribank.data.remote.response.EmptyResponseDto
import com.example.bribank.data.remote.response.EnrolmentResponse
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response

/**
 * @author JOTSA MIKAEL
 * Interface that defines the functions associated
 */
interface EnrolmentDataSource {
    //insert an enrolment
    suspend fun insertEnrolment(enrolment: EnrolmentEntity)

    //manually push enrolments to server
    suspend fun batchSyncPendingEnrolments(
        pendingEnrolments: List<EnrolmentEntity>
    ): Response<EnrolmentResponse>

    //get enrolments in PENDING status
    suspend fun getPendingEnrolments(): List<EnrolmentEntity>

    //update enrolment status after sync
    suspend fun deleteEnrolment(enrolment: EnrolmentEntity)

    //list all enrolments
    fun getAllEnrolments(): Flow<List<EnrolmentEntity>>

    //retry a single failed enrolment
    suspend fun retrySingleEnrolment(enrolment: EnrolmentEntity): Response<EnrolmentResponse>

    //get retry count for an enrolment
    suspend fun getEnrolmentRetryCount(id: Int): Int

    //update enrolment status with detailed information
    suspend fun updateEnrolmentStatus(
        id: Int, 
        status: String, 
        syncedAt: Long?,
        failureReason: String?, 
        canRetry: Boolean, 
        retryCount: Int
    )

}