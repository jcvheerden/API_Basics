package com.example.jetpackapibasics.ui.api

import android.os.Message
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jetpackapibasics.LoanRequest
import com.example.jetpackapibasics.LoanResponse
import com.example.jetpackapibasics.LoanScreen
import com.example.jetpackapibasics.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit

data class LoanScreenState(
    val loans : List<LoanResponse> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class LoanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoanScreenState())
    val uiState: StateFlow<LoanScreenState> = _uiState
    init {
        fetchLoans()
    }

    fun fetchLoans() {
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
        viewModelScope.launch {
            try{
                val loans = RetrofitClient.instance.getLoans()
                _uiState.value = _uiState.value.copy(isLoading = false, loans = loans)

            }catch (e: Exception){
                _uiState.value = _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }

    fun createLoan(amount: Double, memberID: String, message: String)
    {
        viewModelScope.launch {
            try {
                val newLoan = LoanRequest(amount, memberID, message)
                RetrofitClient.instance.createLoan(newLoan)
                fetchLoans()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error="Failed to create loan: ${e.message}")
            }
        }
    }

    fun deleteLoan(loanId: Int){
        viewModelScope.launch {
            try{
                val response = RetrofitClient.instance.deleteLoan(loanId)
                if(response.isSuccessful) {
                    fetchLoans()
                } else {
                    _uiState.value = _uiState.value.copy(error = "Error: ${response.code()} ${response.message()}")
                }
            } catch (e: Exception){
                _uiState.value = _uiState.value.copy(error = "Failed to delete loan: ${e.message}")
            }
        }
    }
}