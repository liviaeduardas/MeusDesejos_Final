package com.example.meusdesejos.models
sealed class SuspendState<out SuccessDataType>

class SuccessState<out SuccessDataType>(val data: SuccessDataType) : SuspendState<SuccessDataType>()
class ErrorState(val message: String) : SuspendState<Nothing>()
class LoadingState : SuspendState<Nothing>()
