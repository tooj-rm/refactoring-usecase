package com.example.prayertimes

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.converter.ConvertWith
import org.junit.jupiter.params.provider.CsvFileSource
import java.util.*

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
        @ConvertWith(ArrayConverter::class) expected: Array<String>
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

        result.assertEquals(expected)
    }
}

fun List<String>.assertEquals(expected: Array<String>) = Assertions.assertArrayEquals(expected, this.toTypedArray())

