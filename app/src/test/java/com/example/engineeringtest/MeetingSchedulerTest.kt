package com.example.engineeringtest

import com.example.engineeringtest.testcase.MeetingScheduler
import com.example.engineeringtest.testcase.TimeRange
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class MeetingSchedulerTest {
    private val scheduler = MeetingScheduler()

    @Test
    fun `test valid intersection returns correct slot`() {
        val diplomatA = listOf(TimeRange(9, 12), TimeRange(14, 16))
        val diplomatB = listOf(TimeRange(10, 12), TimeRange(15, 17))
        val diplomatC = listOf(TimeRange(11, 13), TimeRange(16, 18))

        val result = scheduler.findCommonSlot(listOf(diplomatA, diplomatB, diplomatC))

        assertNotNull(result)
        assertEquals(11, result?.start)
        assertEquals(12, result?.end)
    }

}