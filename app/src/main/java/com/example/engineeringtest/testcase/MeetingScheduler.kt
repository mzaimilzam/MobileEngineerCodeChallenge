package com.example.engineeringtest.testcase

class MeetingScheduler {

    fun findCommonSlot(schedules: List<List<TimeRange>>): TimeRange? {
        if (schedules.isEmpty() || schedules.any { it.isEmpty() }) {
            return null
        }

        val pointers = IntArray(schedules.size) { 0 }
        while (!isAnyScheduleExhausted(schedules, pointers)) {
            var currentMaxStart = Int.MIN_VALUE
            var currentMinEnd = Int.MAX_VALUE
            var diplomatWithEarliestEndIndex = -1

            for (i in schedules.indices) {
                val currentSlot = schedules[i][pointers[i]]

                if (currentSlot.start > currentMaxStart) {
                    currentMaxStart = currentSlot.start
                }
                if (currentSlot.end < currentMinEnd) {
                    currentMinEnd = currentSlot.end
                }

                if (currentSlot.end == currentMinEnd) {
                    diplomatWithEarliestEndIndex = i
                }
            }

            if (currentMaxStart < currentMinEnd) {
                return TimeRange(currentMaxStart, currentMinEnd)
            }

            pointers[diplomatWithEarliestEndIndex]++
        }

        return null
    }

    private fun isAnyScheduleExhausted(
        schedules: List<List<TimeRange>>,
        pointers: IntArray
    ): Boolean {
        for (i in schedules.indices) {
            if (pointers[i] >= schedules[i].size) return true
        }
        return false
    }
}