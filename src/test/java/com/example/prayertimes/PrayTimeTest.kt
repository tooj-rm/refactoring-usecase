package com.example.prayertimes

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.converter.ConvertWith
import org.junit.jupiter.params.provider.CsvFileSource
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.*

private const val LATITUDE = -37.823689

private const val LONGITUDE = 145.121597

private const val TIME_ZONE = 10.0

class PrayTimeTest {
    @ParameterizedTest
    @CsvFileSource(resources = ["/prayerTimeCases.csv"], numLinesToSkip = 1)
    fun `given some input, check times are correct`(
        timeFormat: Int,
        @ConvertWith(DateConverter::class) date: Date,
        calculationMethod: Int,
        asrJuristic: Int,
        adjustHighLats: Int,
        lat: Double,
        lng: Double,
        timeZone: Double,
        @ConvertWith(ArrayConverter::class) expected: List<String>
    ) {
        val prayerTime = PrayTimeCalculator().apply {
            calcMethod = calculationMethod
            this.timeFormat = timeFormat
            this.asrJuristic = asrJuristic
            this.adjustHighLats = adjustHighLats
            tune(intArrayOf(0, 0, 0, 0, 0, 0, 0))
        }

        val calendar = Calendar.getInstance().apply {
            time = date
        }

        val result = prayerTime.getPrayerTimes(calendar, lat, lng, timeZone)

        result.assertEqualsTo(expected)
    }

    @Test
    fun `test case with different maghrib and angles`() {
        val prayerTime = PrayTimeCalculator().apply {
            calcMethod = 0
            timeFormat = 1
            setMaghribAngle(45.0)
            setIshaAngle(30.0)
            setFajrAngle(10.0)
        }

        val result = prayerTime.getPrayerTimes(
            calendarFor(1, 8),
            LATITUDE,
            LONGITUDE,
            TIME_ZONE
        )

        result.assertEqualsTo(
            listOf(
                "06:31 am",
                "07:20 am",
                "12:26 pm",
                "03:11 pm",
                "05:32 pm",
                "12:26 am",
                "12:26 am"
            )
        )
    }

    @Test
    fun `test case with different maghrib and isha minutes`() {
        val prayerTime = PrayTimeCalculator().apply {
            calcMethod = 4
            timeFormat = 0
            setIshaMinutes(10.0)
            setMaghribMinutes(15.0)
        }

        val result = prayerTime.getPrayerTimes(
            calendarFor(1, 8),
            LATITUDE,
            LONGITUDE,
            TIME_ZONE
        )

        result.assertEqualsTo(listOf("05:47", "07:20", "12:26", "15:11", "17:32", "17:47", "00:26"))
    }

    @Test
    fun `test prayer names`() {
        val prayerTime = PrayTimeCalculator()

        assertEquals(
            listOf("Fajr", "Sunrise", "Dhuhr", "Asr", "Sunset", "Maghrib", "Isha"),
            prayerTime.timeNames
        )
    }
}

fun List<String>.assertEqualsTo(expected: List<String>) = assertEquals(expected, this)

private fun getUnixTimestamp(day: Int, month: Int): Long {
    val localDate = LocalDate.of(LocalDate.now().year, month, day)
    return localDate.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli()
}

private fun calendarFor(day: Int, month: Int): Calendar {
    val calendar = Calendar.getInstance().apply {
        time = Date(getUnixTimestamp(day, month))
    }
    return calendar
}