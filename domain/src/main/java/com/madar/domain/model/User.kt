package com.madar.domain.model

import com.madar.domain.model.enums.Gender

data class User(
    val name: String,
    val age: Int,
    val jobTitle: String,
    val gender: Gender
)