package com.madar.data.mappers

import com.madar.data.entity.UserEntity
import com.madar.domain.User

/**
 * Convert Data Entity to Domain Model
 * (Used when fetching data from the Database)
 */
fun UserEntity.toDomain(): User {
    return User(
        name = this.name,
        age = this.age,
        jobTitle = this.jobTitle,
        gender = this.gender
    )
}

/**
 * Convert Domain Model to Data Entity
 * (Used when saving data to the Database)
 */
fun User.toEntity(): UserEntity {
    return UserEntity(
        name = this.name,
        age = this.age,
        jobTitle = this.jobTitle,
        gender = this.gender
    )
}