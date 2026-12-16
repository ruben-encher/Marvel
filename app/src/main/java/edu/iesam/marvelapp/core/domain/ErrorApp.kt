package edu.iesam.marvelapp.core.domain


sealed class ErrorApp : Exception() {
    data object Internet : ErrorApp()
    data object LocalData : ErrorApp()
    data object RemoteData : ErrorApp()
    data object Unknown : ErrorApp()
}