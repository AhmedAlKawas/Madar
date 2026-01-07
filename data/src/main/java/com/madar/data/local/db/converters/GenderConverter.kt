package com.madar.data.local.db.converters

import androidx.room.TypeConverter
import com.madar.domain.enums.Gender

class GenderConverter {
    @TypeConverter
    fun fromGender(gender: Gender): String {
        return gender.name
    }

    @TypeConverter
    fun toGender(gender: String): Gender {
        return Gender.valueOf(gender)
    }
}