package com.example.engineeringtest

import com.example.engineeringtest.testcase.CircularPalindromeValidator
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CircularPalindromeTest {

    private val validator = CircularPalindromeValidator()

    @Test
    fun `test standard palindrome returns true`() {
        assertTrue(validator.isCircularPalindrome("racecar"))
    }

    @Test
    fun `test mixed case input returns true`() {
        assertTrue(validator.isCircularPalindrome("mAlAyAlaM"))
    }

    @Test
    fun `test non palindrome returns false`() {
        assertFalse(validator.isCircularPalindrome("hello world"))
    }

    @Test
    fun `test complex circular palindrome`() {
        assertTrue(validator.isCircularPalindrome("110"))
    }
}