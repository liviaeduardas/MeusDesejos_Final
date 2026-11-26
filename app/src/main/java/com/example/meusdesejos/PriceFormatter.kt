package com.example.meusdesejos

import java.util.Locale

private val brazilLocale: Locale = Locale.forLanguageTag("pt-BR")

// Converte um preço em centavos (ex: 1999) para texto (ex: "US$ 19,99").
// A API DummyJSON envia os preços em dólar.
fun formatPrice(priceInCents: Int): String {
    return "US\$ %.2f".format(brazilLocale, priceInCents / 100.0)
}
