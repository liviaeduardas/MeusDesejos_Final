package com.example.meusdesejos.models

// Representa os estados de uma operação assíncrona (carregando, erro ou sucesso).
// SuccessDataType é um tipo GENÉRICO: cada tela define depois o tipo do dado.
// "out" significa que a classe só PRODUZ esse tipo (nunca recebe).
sealed class SuspendState<out SuccessDataType>

class SuccessState<out SuccessDataType>(val data: SuccessDataType) : SuspendState<SuccessDataType>()
class ErrorState(val message: String) : SuspendState<Nothing>()
class LoadingState : SuspendState<Nothing>()
