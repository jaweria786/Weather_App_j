package com.india.wheatherapp_j.domain

import WeatherResponse
import com.india.wheatherapp_j.data.remote.api.WeatherApiService
import retrofit2.Response
import javax.inject.Inject

class WeatherRepository @Inject constructor(private val weatherService: WeatherApiService) {
    private val apiKey = "1ef769caaemsh641935ffd87d8fap1fbcc4jsn5582ec125eea"

    suspend fun getFiveDayForecast(
        latitude: Double,
        longitude: Double
    ): Response<WeatherResponse> {
        return weatherService.getFiveDayForecast(
            latitude = latitude,
            longitude = longitude,
            apiKey = apiKey
        )
    }
}