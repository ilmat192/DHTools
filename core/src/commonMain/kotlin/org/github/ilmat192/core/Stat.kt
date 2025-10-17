package org.github.ilmat192.core

// Technically the right term is 'Characteristic' but it's too long
// and ambiguous if shortened to just 'Char'. So we use term 'Stat'
sealed class Stat(
    val name: String,
    val description: String
) {
    constructor(name: String) : this(name, name)

    data object WS : Stat("WS", "Навык рукопашной")
    data object BS : Stat("BS", "Навык стрельбы")
    data object Strength : Stat("Сила")
    data object Toughness : Stat("Выносливость")
    data object Agility : Stat("Ловкость")
    data object Intelligence : Stat("Интеллект")
    data object Perception : Stat("Восприятие")
    data object Willpower : Stat("Сила воли")
    data object Fellowship : Stat("Общительность")
    data object Influence : Stat("Влияние")

    companion object {
        val all: List<Stat> by lazy {
            listOf(
                WS, BS, Strength, Toughness, Agility,
                Intelligence, Perception, Willpower, Fellowship, Influence
            )
        }
    }
}

