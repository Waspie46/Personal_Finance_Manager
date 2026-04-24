package com.example.personal_finance_manager

class FinanceManager {

    fun calculateRemaining(finance: FinanceModel): Double {
        return finance.salary - (finance.rent + finance.food)
    }

    fun calculateSavings(finance: FinanceModel, percent: Int): Double {
        return finance.salary * percent / 100
    }
}