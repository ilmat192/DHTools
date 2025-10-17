import org.github.ilmat192.core.*
import org.github.ilmat192.core.SkillContainer.SkillInfo
import org.github.ilmat192.core.SpecializedSkill.ForbiddenLore
import org.github.ilmat192.core.SpecializedSkill.ScholasticLore
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SkillTest {

    @Test
    fun testGetSpecializedSkill() {
        val skills = SkillContainer()
        skills.add(ScholasticLore("Necrons"))
        skills.add(ScholasticLore("Adeptus Astartes"), SkillLevel.PLUS_10)
        skills.add(ForbiddenLore("Eldar"))
        skills.add(RegularSkill.Dodge, SkillLevel.PLUS_0)

        val specSkills = skills.getSpecialized(ScholasticLore::class).sortedBy { it.skill.name }
        assertEquals(2, specSkills.size)

        assertEquals("Учёные знания (Adeptus Astartes)", specSkills[0].skill.name)
        assertEquals("Adeptus Astartes", specSkills[0].skill.specialization)
        assertEquals(SkillLevel.PLUS_10, specSkills[0].level)

        assertEquals("Учёные знания (Necrons)", specSkills[1].skill.name)
        assertEquals("Necrons", specSkills[1].skill.specialization)
        assertEquals(SkillLevel.PLUS_0, specSkills[1].level)
    }

    @Test
    fun testIteration() {
        val expected = listOf(
            SkillInfo(ScholasticLore("Necrons"), SkillLevel.PLUS_0),
            SkillInfo(ScholasticLore("Adeptus Astartes"), SkillLevel.PLUS_10),
            SkillInfo(ForbiddenLore("Eldar"), SkillLevel.PLUS_20),
            SkillInfo(RegularSkill.Dodge, SkillLevel.PLUS_30)
        ).sortedBy { it.skill.name }
        val skills = SkillContainer()
        expected.forEach {
            skills.add(it.skill, it.level)
        }
        val actual = mutableListOf<SkillInfo<*>>()
        for (info in skills) {
            actual.add(info)
        }
        assertContentEquals(expected, actual.sortedBy { it.skill.name })
    }
}