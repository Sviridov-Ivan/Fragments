package com.example.sp18nestedfragment

// Интерфейс для управления нашим ViewPager'ом из фрагментов, которые он содержит.
interface SelectPage {
    fun navigateTo(page: Int)
}