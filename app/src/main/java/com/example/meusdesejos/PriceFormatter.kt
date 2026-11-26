package com.example.meusdesejos

import java.util.Locale

private val brazilLocale: Locale = Locale.forLanguageTag("pt-BR")

fun formatPrice(priceInCents: Int): String {
    return "US\$ %.2f".format(brazilLocale, priceInCents / 100.0)
}
