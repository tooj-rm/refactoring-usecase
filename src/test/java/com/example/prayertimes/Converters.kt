package com.example.prayertimes

import org.junit.jupiter.params.converter.SimpleArgumentConverter
import java.text.SimpleDateFormat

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