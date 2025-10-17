import org.github.ilmat192.core.Stat
import org.github.ilmat192.core.StatContainer
import org.junit.Test
import kotlin.test.assertEquals

class StatTest {
    @Test
    fun testIteration() {
        val stats = StatContainer { stat -> StatContainer.Info(stat, 0u) }
        val expectedContent = Stat.all.toSet()
        val actualContent = mutableSetOf<Stat>()
        for (statValue in stats) {
            actualContent.add(statValue.stat)
        }
        assertEquals(expectedContent, actualContent.toSet())
    }
}