package com.example.bribank.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkRequest
import androidx.work.WorkerParameters
import com.example.bribank.data.datasource.enrolment.EnrolmentDataSource
import com.example.bribank.data.local.remoteConfig.enrolment.EnrolmentEntity
import com.example.bribank.data.local.enrolment.EnrolmentStatus
import com.google.gson.Gson  // Add this import
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.delay
import java.util.concurrent.TimeUnit
import androidx.work.WorkManager
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import android.util.Log
import javax.inject.Inject


/**
 * @Jotsa Mikael
 * 1. Adaptive Scheduling
 * Uses PeriodicWorkRequest with constraints
 * Adjusts sync frequency based on results
 * Respects network and battery conditions
 * 2. Robust Error Handling
 * Distinguishes between retryable and permanent failures
 * Uses exponential backoff for retries
 * Handles authentication failures properly
 * 3. Batching and Rate Limiting
 * Processes enrolments in small batches
 * Adds delays between requests to avoid overwhelming server
 * Prevents timeouts on large sync operations
 * 4. Smart Constraints
 * Only syncs when network is available
 * Respects battery level
 * Can be configured for different network types (WiFi vs mobile)
 * 5. Conflict Resolution
 * Marks failed enrolments appropriately
 * Provides different handling for client vs server errors
 * Allows for manual intervention on permanent failures
 * 6. Monitoring and Observability
 * Tracks success/failure counts
 * Provides clear result codes
 * Can be monitored through WorkManager
 * This approach is much more production-ready and will handle edge cases gracefully while being efficient with system resources.
 *
 */
@HiltWorker
class EnrolmentSyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val enrolmentDataSource: EnrolmentDataSource
) : CoroutineWorker(appContext, workerParams) {

    companion object {
        private const val MAX_RETRIES = 3
        private const val BATCH_SIZE = 5
        private const val RATE_LIMIT_DELAY_MS = 1000L // 1 second between requests
    }


    override suspend fun doWork(): Result {
        Log.d("EnrolmentSyncWorker", "Starting sync work")

        /*try {
            val pendingEnrolments = getPendingEnrolments()
            Log.d("EnrolmentSyncWorker", "Found ${pendingEnrolments.size} pending enrollments")

            if (pendingEnrolments.isEmpty()) {
                scheduleNextSync()
                return Result.success()
            }

            var successCount = 0
            var failureCount = 0

            // Process enrolments in batches
            pendingEnrolments.chunked(BATCH_SIZE).forEach { batch ->
                val result = syncEnrolmentBatch(batch)
                when (result) {
                    SyncResult.SUCCESS -> successCount += batch.size
                    SyncResult.FAILED -> failureCount += batch.size
                    SyncResult.RETRY -> return Result.retry()
                }

                delay(RATE_LIMIT_DELAY_MS)
            }

            scheduleNextSync(successCount, failureCount)

            when {
                failureCount == 0 -> Result.success()
                successCount > 0 -> Result.success()
                else -> Result.retry()
            }
            Log.d("EnrolmentSyncWorker", "Sync completed successfully")
            return Result.success()
        } catch (e: Exception) {
            Log.e("EnrolmentSyncWorker", "Sync failed", e)
            return Result.retry()
        }*/
     return Result.success()
    }

    private suspend fun getPendingEnrolments(): List<EnrolmentEntity> {
        return enrolmentDataSource.getPendingEnrolments()
    }


    /*private suspend fun syncEnrolmentBatch(enrolments: List<EnrolmentEntity>): SyncResult {
        return try {
            // Build complete multipart request with all data and files
            val multipartBuilder = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("enrolments", createEnrolmentsJson(enrolments))

            // Add all files to the same builder
            enrolments.forEach { enrolment ->
                addEnrolmentFilesToBuilder(enrolment, multipartBuilder)
            }

            // Build the complete request
            val completeRequestBody = multipartBuilder.build()

            // Send request
            val response = enrolmentDataSource.batchSyncPendingEnrolments(completeRequestBody)

            when {
                response.isSuccessful -> {
                    val responseBody = response.body()
                    if (responseBody?.success == true) {
                        // Process results
                        responseBody.data?.results?.forEach { result ->
                            when (result.status) {
                                "SYNCED" -> {
                                    enrolmentDataSource.updateEnrolmentStatus(
                                        result.localId.toInt(),
                                        EnrolmentStatus.SYNCED.toString(),
                                        System.currentTimeMillis()

                                    )
                                }
                                "FAILED" -> {
                                    enrolmentDataSource.updateEnrolmentStatus(
                                        result.localId.toInt(),
                                        EnrolmentStatus.FAILED.toString(),
                                        System.currentTimeMillis()

                                    )
                                }
                            }
                        }
                        SyncResult.SUCCESS
                    } else {
                        SyncResult.FAILED
                    }
                }
                response.code() == 401 -> {
                    // Authentication failed
                    SyncResult.FAILED
                }
                response.code() in 400..499 -> {
                    // Client error - mark as failed
                    enrolments.forEach { enrolment ->
                        enrolmentDataSource.updateEnrolmentStatus(
                            enrolment.id!!,
                            EnrolmentStatus.FAILED.toString(),
                            System.currentTimeMillis()

                        )
                    }
                    SyncResult.FAILED
                }
                else -> {
                    // Server error - retry
                    SyncResult.RETRY
                }
            }
        } catch (e: Exception) {
            when (e) {
                is java.net.UnknownHostException,
                is java.net.SocketTimeoutException,
                is java.net.ConnectException -> {
                    SyncResult.RETRY
                }
                else -> {
                    // Mark as failed
                    enrolments.forEach { enrolment ->
                        enrolmentDataSource.updateEnrolmentStatus(
                            enrolment.id!!,
                            EnrolmentStatus.FAILED.toString(),
                            System.currentTimeMillis()

                        )
                    }
                    SyncResult.FAILED
                }
            }
        }
    }*/

    private fun addEnrolmentFilesToBuilder(
        enrolment: EnrolmentEntity,
        builder: MultipartBody.Builder
    ) {
        // Add selfie
        enrolment.selfiePath?.let { path ->
            val file = File(path)
            if (file.exists()) {
                val fileBody = file.asRequestBody("image/*".toMediaTypeOrNull())
                builder.addFormDataPart(
                    "selfie_${enrolment.id}",
                    file.name,
                    fileBody
                )
            }
        }

        // Add ID front
        enrolment.idFrontPath?.let { path ->
            val file = File(path)
            if (file.exists()) {
                val fileBody = file.asRequestBody("image/*".toMediaTypeOrNull())
                builder.addFormDataPart(
                    "idFront_${enrolment.id}",
                    file.name,
                    fileBody
                )
            }
        }

        // Add ID back
        enrolment.idBackPath?.let { path ->
            val file = File(path)
            if (file.exists()) {
                val fileBody = file.asRequestBody("image/*".toMediaTypeOrNull())
                builder.addFormDataPart(
                    "idBack_${enrolment.id}",
                    file.name,
                    fileBody
                )
            }
        }

        // Add signed contract
        enrolment.signedContractPath?.let { path ->
            val file = File(path)
            if (file.exists()) {
                val fileBody = file.asRequestBody("image/*".toMediaTypeOrNull())
                builder.addFormDataPart(
                    "signedContract_${enrolment.id}",
                    file.name,
                    fileBody
                )
            }
        }
    }

    private fun createEnrolmentsJson(enrolments: List<EnrolmentEntity>): String {
        val enrolmentDtos = enrolments.map { enrolment ->
            mapOf(
                "firstName" to enrolment.firstName,
                "lastName" to enrolment.lastName,
                "gender" to enrolment.gender,
                "phone" to enrolment.phone,
                "uniqueIdentifierNumber" to enrolment.uniqueIdentifierNumber,
                "dateOfBirth" to enrolment.dateOfBirth.toString(),
                "residentialAddress" to enrolment.residentialAddress,
                "governmentIdType" to enrolment.governmentIdType,
                "deviceId" to "", // Add device ID from DeviceIdProvider
                "localId" to enrolment.id,
                "createdAt" to enrolment.createdAt.toString()
            )
        }

        return Gson().toJson(enrolmentDtos)
    }

    private fun scheduleNextSync(successCount: Int = 0, failureCount: Int = 0) {
        val delayMinutes = when {
            failureCount > 0 -> 1L
            successCount > 0 -> 5L
            else -> 15L
        }

        val syncWorkRequest = PeriodicWorkRequestBuilder<EnrolmentSyncWorker>(
            delayMinutes, TimeUnit.MINUTES
        ).setConstraints(
            Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .setRequiresBatteryNotLow(true)
                .setRequiresCharging(false)
                .build()
        ).setBackoffCriteria(
            BackoffPolicy.EXPONENTIAL,
            WorkRequest.MIN_BACKOFF_MILLIS,
            TimeUnit.MILLISECONDS
        ).build()

        WorkManager.getInstance(applicationContext)
            .enqueueUniquePeriodicWork(
                "enrolment_sync",
                ExistingPeriodicWorkPolicy.REPLACE,
                syncWorkRequest
            )
    }

    private fun handleException(e: Exception): Result {
        return when (e) {
            is java.net.UnknownHostException,
            is java.net.SocketTimeoutException,
            is java.net.ConnectException -> {
                Result.retry()
            }
            else -> {
                Result.failure()
            }
        }
    }

    private enum class SyncResult {
        SUCCESS, FAILED, RETRY
    }
}