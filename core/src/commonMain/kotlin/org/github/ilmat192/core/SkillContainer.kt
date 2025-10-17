package org.github.ilmat192.core

import kotlin.reflect.KClass

class SkillContainer: Iterable<SkillContainer.SkillInfo<*>> {

    data class SkillInfo<out T: Skill>(val skill: T, val level: SkillLevel)

    private val storage: MutableMap<Skill, SkillLevel> = mutableMapOf()

    operator fun get(skill: Skill): SkillLevel? = storage[skill]

    operator fun set(skill: Skill, level: SkillLevel) {
        storage[skill] = level
    }

    operator fun contains(skill: Skill): Boolean = skill in storage

    fun remove(skill: Skill) {
        storage.remove(skill)
    }

    fun add(skill: Skill, level: SkillLevel = SkillLevel.PLUS_0): Boolean {
        if (skill in this) {
            return false
        }
        this[skill] = level
        return true
    }

    fun getSpecialized(clazz: KClass<out SpecializedSkill>): List<SkillInfo<SpecializedSkill>> =
        storage.filter {
            it.key::class == clazz
        }.map {
            assert(it.key is SpecializedSkill)
            SkillInfo(it.key as SpecializedSkill, it.value)
        }

    override operator fun iterator(): Iterator<SkillInfo<*>> = iterator {
        for ((skill, level) in storage) {
            yield(SkillInfo(skill, level))
        }
    }

    // TODO: Getter for specialized skills.

    // TODO: Cache specialized skills
}