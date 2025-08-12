package com.example.jetpackapibasics.ui

import android.R.attr.contentDescription
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jetpackapibasics.LoanItem
import com.example.jetpackapibasics.LoanResponse
import com.example.jetpackapibasics.ui.api.LoanViewModel
import retrofit2.http.DELETE

@Composable
fun LoanListScreen(
    loanViewModel: LoanViewModel,
    onNavigateToCreate: () -> Unit
) {
    val uiState by loanViewModel.uiState.collectAsState()

    Scaffold(
        floatingActionButton = {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
                FloatingActionButton(onClick = onNavigateToCreate) {
                    Icon(Icons.Default.Add, contentDescription = "Create Loan")
                }

                FloatingActionButton(onClick = {loanViewModel.fetchLoans()}) {
                    Icon(Icons.Default.Refresh, contentDescription = "Refresh Loans")
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            when{
                uiState.isLoading -> CircularProgressIndicator()
                uiState.error != null -> Text(text = uiState.error!!, color = MaterialTheme.colorScheme.error)
                else -> LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.loans) { loan ->
                        LoanItem(
                            loan = loan,
                            onDelete = { loanViewModel.deleteLoan(loan.loanID)}
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LoanItem(loan: LoanResponse, onDelete: () -> Unit){
    Card(modifier = Modifier.fillMaxSize()){
        Row(
            modifier = Modifier.padding(start = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f).padding(vertical = 16.dp)) {
                Text("Loan ID: ${loan.loanID}", style = MaterialTheme.typography.titleMedium)
                Text("Member: ${loan.memberID}", style = MaterialTheme.typography.bodySmall)
                Text("Amount: ${loan.amount}", style = MaterialTheme.typography.bodyLarge)
            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete Loan",
                    tint = MaterialTheme.colorScheme.error
                )
            }

        }
    }
}