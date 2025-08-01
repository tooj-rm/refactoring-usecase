package com.example.prayertimes

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class FormatTimeTest {
    @Test
    fun `test converting time to 12h`() {
        val prayerTime = PrayTimeCalculator()

        Assertions.assertEquals(
            prayerTime.floatToTime24(14.5),
            "14:30"
        )

        Assertions.assertEquals(
            prayerTime.floatToTime12NS(12.25),
            "12:15"
        )

        Assertions.assertEquals(
            prayerTime.floatToTime12(13.25, false),
            "01:15 pm"
        )

        Assertions.assertEquals(
            prayerTime.floatToTime12(Double.NaN, false),
            "-----"
        )
    }
}