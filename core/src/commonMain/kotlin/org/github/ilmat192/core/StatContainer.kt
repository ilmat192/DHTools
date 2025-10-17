package org.github.ilmat192.core

class StatContainer<T: StatContainer.Info>(private val valueFactory: ValueFactory<T>):
    Iterable<T> {

    open class Info(val stat: Stat, var value: UInt)

    constructor(create: (stat: Stat) -> T): this(ValueFactory<T> { stat -> create(stat) })

    private val storage = HashMap<Stat, T>(Stat.all.size)

    init {
        Stat.all.forEach { stat ->
            storage[stat] = valueFactory.create(stat)
        }
    }

    fun interface ValueFactory<out T : Info> {
        fun create(stat: Stat): T
    }

    operator fun get(stat: Stat): T {
        return storage.getValue(stat)
    }

    var ws: UInt
        get() = this[Stat.WS].value
        set(v) {
            this[Stat.WS].value = v
        }

    var bs: UInt
        get() = this[Stat.BS].value
        set(v) {
            this[Stat.BS].value = v
        }

    var strength: UInt
        get() = this[Stat.Strength].value
        set(v) {
            this[Stat.Strength].value = v
        }

    var toughness: UInt
        get() = this[Stat.Toughness].value
        set(v) {
            this[Stat.Toughness].value = v
        }

    var agility: UInt
        get() = this[Stat.Agility].value
        set(v) {
            this[Stat.Agility].value = v
        }

    var intelligence: UInt
        get() = this[Stat.Intelligence].value
        set(v) {
            this[Stat.Intelligence].value = v
        }

    var perception: UInt
        get() = this[Stat.Perception].value
        set(v) {
            this[Stat.Perception].value = v
        }

    var willpower: UInt
        get() = this[Stat.Willpower].value
        set(v) {
            this[Stat.Willpower].value = v
        }

    var fellowship: UInt
        get() = this[Stat.Fellowship].value
        set(v) {
            this[Stat.Fellowship].value = v
        }

    var influence: UInt
        get() = this[Stat.Influence].value
        set(v) {
            this[Stat.Influence].value = v
        }

    override operator fun iterator(): Iterator<T> = iterator {
        yieldAll(storage.values)
    }
}