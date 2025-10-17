package org.github.ilmat192.core

class Talent(
    val name: String,
    val rank: Rank,
    val shortDescription: String,
    val fullDescription: String = ""
) {
    enum class Rank {
        R1, R2, R3
    }
}