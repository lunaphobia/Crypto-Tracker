package app.example.cryptotracker.presentation.util

import java.text.NumberFormat
import java.util.Locale
import kotlin.math.absoluteValue

fun Double?.asUsd(): String {
    val value = this ?: return "-"
    return NumberFormat.getCurrencyInstance(Locale.US).apply {
        maximumFractionDigits = if (value.absoluteValue < 1) 6 else 2
        minimumFractionDigits = 2
    }.format(value)
}

fun Long?.asMarketCap(): String {
    val value = this ?: return "-"
    return NumberFormat.getCurrencyInstance(Locale.US).apply {
        maximumFractionDigits = 0
    }.format(value)
}

fun Double?.asPercent(): String {
    val value = this ?: return "-"
    val sign = if (value > 0) "+" else ""
    return "$sign${String.format(Locale.US, "%.2f", value)}%"
}
