package com.example.myfirstkotlinapp

import kotlin.random.Random

class ListProcessor {


    fun generateRandomList(): List<Int> {
        // Генерируем список
        val size = Random.nextInt(10, 21)
        return List(size) { Random.nextInt(-10, 11) }
    }

    fun findFirstNegativeIndex(list: List<Int>): Int {
        return list.indexOfFirst { it < 0 }
    }

    fun findLastPositiveIndex(list: List<Int>): Int {
        return list.indexOfLast { it > 0 }
    }
}