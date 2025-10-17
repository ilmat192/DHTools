package org.github.ilmat192.core

abstract class Character {
    open class StatInfo(val character: Character, stat: Stat, value: UInt): StatContainer.Info(stat, value)

    // TODO: Can we simply avoid leaking this here?
    @Suppress("LeakingThis")
    val stats = StatContainer(statValueFactory)
    val skills = SkillContainer()

    protected open val statValueFactory: StatContainer.ValueFactory<StatInfo>
        get() = StatContainer.ValueFactory { stat -> StatInfo(this@Character, stat, 0u) }
}

class PlayerCharacter(): Character() {
    class StatInfo(character: Character, stat: Stat, value: UInt): Character.StatInfo(character, stat, value)

    protected override val statValueFactory: StatContainer.ValueFactory<StatInfo>
        get() = StatContainer.ValueFactory { stat -> StatInfo(this@PlayerCharacter, stat, 0u) }
}

class NPC: Character() {
    // TODO
}