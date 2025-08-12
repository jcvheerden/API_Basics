package com.example.jetpackapibasics.ui.api

import com.example.jetpackapibasics.LoanResponse

sealed interface LoanUIState {
    data object Loading: LoanUIState
    data class Success(val loans: List<LoanResponse>): LoanUIState
    data class Error(val message: String) : LoanUIState
}