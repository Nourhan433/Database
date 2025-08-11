package com.example.databasee

import androidx.room.TypeConverter
import androidx.room.TypeConverters
import java.util.Date

class Converters {


    @TypeConverter
    fun fromTimestamp(value:Long): Date?{
        return value?.let{
            Date(it)
        }
    }

    @TypeConverter
    fun datetoTimestamp(date:Date?):Long?{
        return date?.time
    }

}