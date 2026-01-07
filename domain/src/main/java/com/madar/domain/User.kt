package com.madar.domain

import com.madar.domain.enums.Gender

data class User(
    val name: String,
    val age: Int,
    val jobTitle: String,
    val gender: Gender
)