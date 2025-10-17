import org.github.ilmat192.core.NPC
import org.github.ilmat192.core.Stat
import kotlin.test.Test
import kotlin.test.assertEquals

class CharacterTest {

    @Test
    fun smoke() {
        val npc = NPC()
        assertEquals(0u, npc.stats.bs)
        npc.stats.bs = 35u
        assertEquals(35u, npc.stats.bs)
        assertEquals(35u, npc.stats[Stat.BS].value)
        assertEquals(Stat.BS, npc.stats[Stat.BS].stat)
    }



}