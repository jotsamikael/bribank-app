package com.example.bribank.ui.coreservices.sale.cardpayment

import android.app.Application
import android.os.Bundle
import android.os.RemoteException
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sunyard.api.emv.OnWaitCardListener
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CardPaymentViewModel @Inject constructor(
    private val application: Application, // Inject application context
) : ViewModel() {
    private val _cardSearchResult = MutableLiveData<String>()
    val cardSearchResult: LiveData<String> = _cardSearchResult

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading


}
    
