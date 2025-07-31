import com.example.prayertimes.PrayTimeCalculator
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.converter.ConvertWith
import org.junit.jupiter.params.converter.SimpleArgumentConverter
import org.junit.jupiter.params.provider.CsvFileSource
import java.text.SimpleDateFormat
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

class ArrayConverter() : SimpleArgumentConverter() {
    override fun convert(source: Any?, targetType: Class<*>?): Any? {
        if (source is String) {
            return source.split(",").map { it.trim() }.toTypedArray()
        }

        throw IllegalArgumentException("Cannot convert $source to Array")
    }

}

class DateConverter() : SimpleArgumentConverter() {
    override fun convert(source: Any?, targetType: Class<*>?): Any? {
        if (source is String) {
            val format = SimpleDateFormat("MM/dd")
            return format.parse(source)
        }

        throw IllegalArgumentException("Cannot convert $source to Date")
    }
}
