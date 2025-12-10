package com.example.engineeringtest.testcase

class CircularPalindromeValidator {
    fun isCircularPalindrome(word: String?): Boolean {
        if (word.isNullOrBlank() || word.length <= 1) {
            return false
        }
        val normalized = word.lowercase()
        val length = normalized.length
        val doubledParams = normalized + normalized

        for (i in 0 until length) {
            if (isPalindromeRange(doubledParams, i, i + length - 1)) {
                return true
            }
        }

        return false
    }

    private fun isPalindromeRange(text: String, start: Int, end: Int): Boolean {
        var left = start
        var right = end

        while (left < right) {
            if (text[left] != text[right]) {
                return false
            }
            left++
            right--
        }
        return true
    }
}