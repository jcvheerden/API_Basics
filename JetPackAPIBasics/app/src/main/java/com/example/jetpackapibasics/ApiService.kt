package com.example.jetpackapibasics

import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    //Retrieve a list of the loans from the API
    @GET("/loans")
    suspend fun getLoans():List<LoanResponse>

    @POST("/loans")
    suspend fun createLoan(@Body loanRequest: LoanRequest)

    @DELETE("/loans/{id}")
    suspend fun deleteLoan(@Path("id") loanId: Int): Response<Unit>

}

object RetrofitClient{
    private const val BASE_URL = "https://opsc.azurewebsites.net/"

    val instance: ApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(ApiService::class.java)

    }
}