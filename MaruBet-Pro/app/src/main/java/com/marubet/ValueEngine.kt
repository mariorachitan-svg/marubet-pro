package com.marubet

object ValueEngine {

    fun calculateValue(probability: Double, odds: Double): Double {
        return (probability * odds) - 1
    }

    fun isValueBet(value: Double): Boolean {
        return value > 0
    }
}