import com.example.prayertimes.PrayTimeCalculator
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.*
import kotlin.arrayOf

class PrayTimeTest {
    @Test
    fun `given some input, check times are correct`() {
        val prayerTime = PrayTimeCalculator().apply {
            timeFormat = 1
            calcMethod = 0
            asrJuristic = 0
            adjustHighLats = 3
        }

        val result = prayerTime.getPrayerTimes(
            calendarFor(31, 7),
            -37.823689,
            145.121597,
            10.0
        )

        Assertions.assertArrayEquals(
            arrayOf("06:01 am", "07:21 am", "12:26 pm", "03:11 pm", "05:31 pm", "05:49 pm", "06:41 pm"),
            result.toArray()
        )
    }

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
}