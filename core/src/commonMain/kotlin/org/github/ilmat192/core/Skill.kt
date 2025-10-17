package org.github.ilmat192.core

enum class SkillLevel(val visibleName: String, val modifier: Int) {
    // NONE("None", -20),    // TODO: Do we need it?
    PLUS_0 ("+0",  0),
    PLUS_10("+10", 10),
    PLUS_20("+20", 20),
    PLUS_30("+30", 30)
}

abstract class Skill(val name: String, val baseStat: Stat) {
    override fun equals(other: Any?): Boolean =
        other is Skill && other.name == name && other.baseStat == baseStat

    override fun hashCode(): Int =
        name.hashCode() * 31 + baseStat.hashCode()
}

sealed class RegularSkill(name: String, baseStat: Stat): Skill(name, baseStat) {
    // TODO: Check the list.
    // Ловкость (Ag)
    data object Acrobatics         : RegularSkill("Акробатика", Stat.Agility)
    data object Dodge              : RegularSkill("Уклонение", Stat.Agility)
    data object OperateAeronautica : RegularSkill("Управление (Аэронавтика)", Stat.Agility)
    data object OperateSurface     : RegularSkill("Управление (Наземная)", Stat.Agility)
    data object OperateVoidship    : RegularSkill("Управление (Пустотная)", Stat.Agility)
    data object SleightOfHand      : RegularSkill("Ловкость рук", Stat.Agility)
    data object Stealth            : RegularSkill("Скрытность", Stat.Agility)


    // Сила (S)
    data object Athletics          : RegularSkill("Атлетика", Stat.Strength)
    data object Intimidate         : RegularSkill("Запугивание", Stat.Strength)

    // Восприятие (Per)
    data object Awareness          : RegularSkill("Бдительность", Stat.Perception)
    data object Scrutiny           : RegularSkill("Проницательность", Stat.Perception)
    data object Survival           : RegularSkill("Выживание", Stat.Perception)
    data object Psyniscience       : RegularSkill("Психонаука", Stat.Perception)

    // Интеллект (Int)
    data object Security           : RegularSkill("Безопасность", Stat.Intelligence)
    data object Commerce           : RegularSkill("Коммерция", Stat.Intelligence)
    data object Logic              : RegularSkill("Логика", Stat.Intelligence)
    data object Medicae            : RegularSkill("Медика", Stat.Intelligence)
    data object NavigateSurface    : RegularSkill("Навигация (Наземная)", Stat.Intelligence)
    data object NavigateStellar    : RegularSkill("Навигация (Звёздная)", Stat.Intelligence)
    data object NavigateWarp       : RegularSkill("Навигация (Варп)", Stat.Intelligence)
    data object TechUse            : RegularSkill("Техпользование", Stat.Intelligence)

    // Общительность (Fel)
    data object Charm              : RegularSkill("Обаяние", Stat.Fellowship)
    data object Deceive            : RegularSkill("Обман", Stat.Fellowship)
    data object Inquiry            : RegularSkill("Дознание", Stat.Fellowship)
    data object Command            : RegularSkill("Командование", Stat.Fellowship)

    // Навык рукопашной (WS)
    data object Parry              : RegularSkill("Парирование", Stat.WS)

    // Сила воли (WP)
    data object Interrogation      : RegularSkill("Допрос", Stat.Willpower)
}

sealed class SpecializedSkill(
    val baseName: String,
    val specialization: String,
    baseStat: Stat
): Skill("$baseName ($specialization)", baseStat) {
    // Знания.
    class CommonLore(specialization: String):     SpecializedSkill("Общие знания", specialization, Stat.Intelligence)
    class ScholasticLore(specialization: String): SpecializedSkill("Учёные знания", specialization, Stat.Intelligence)
    class ForbiddenLore(specialization: String):  SpecializedSkill("Запретные знания", specialization, Stat.Intelligence)

    // Лингвистика.
    class Linguistics(specialization: String): SpecializedSkill("Лингвистика", specialization, Stat.Intelligence)

    // Ремесло.
    class Trade(specialization: String) : SpecializedSkill("Ремесло", specialization, Stat.Intelligence)

    companion object {
        val allClasses = listOf(
            CommonLore::class, ScholasticLore::class, ForbiddenLore::class, Linguistics::class, Trade::class
        )
    }
}













