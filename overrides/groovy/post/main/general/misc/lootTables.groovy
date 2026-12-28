package post.main.general.misc

import com.cleanroommc.groovyscript.event.LootTablesLoadedEvent
import net.minecraft.item.ItemStack
import net.minecraft.world.storage.loot.LootPool

// Replace EIO ingots with GregTech / Nomi Labs ones
event_manager.listen { LootTablesLoadedEvent event ->
    var replaceEntry = { LootPool pool, String orig, ItemStack replacement, float chance ->
        pool.removeEntry(orig)
        pool.addEntry(event.loot.entryBuilder()
            .name("${replacement.item.registryName}:${replacement.metadata}")
            .item(replacement)
            .randomChance(chance)
            .weight(1).quality(1)
            .setCount(replacement.count) // Metadata is already set by grs automatically when we enter stack
            .build())
    }

    // Names, Chances and Stacks are taken from LootManager and the JSONs in EIO.
    // The LootManager actually specifies a range of stack sizes, but by purpose or accident,
    // EIO only uses the minimum. Thus we use the minimum.
    var mineshaft = event.loot.getTable('enderio:chests/abandoned_mineshaft').getPool('Ender IO')
    replaceEntry(mineshaft, 'enderio:item_alloy_ingot:6', metaitem('nomilabs:ingotDarkSteel'), 0.05f)

    var dungeon = event.loot.getTable('enderio:chests/simple_dungeon').getPool('Ender IO')
    replaceEntry(dungeon, 'enderio:item_alloy_ingot:6', metaitem('nomilabs:ingotDarkSteel'), 0.25f)

    var blacksmith = event.loot.getTable('enderio:chests/village_blacksmith').getPool('Ender IO')
    replaceEntry(blacksmith, 'enderio:item_alloy_ingot:0', metaitem('nomilabs:ingotElectricalSteel') * 2, 0.2f)
    replaceEntry(blacksmith, 'enderio:item_alloy_ingot:3', metaitem('ingotRedAlloy') * 3, 0.35f)
    replaceEntry(blacksmith, 'enderio:item_alloy_ingot:6', metaitem('nomilabs:ingotDarkSteel') * 3, 0.35f)
    replaceEntry(blacksmith, 'enderio:item_alloy_ingot:5', metaitem('nomilabs:ingotPulsatingIron'), 0.3f)
    replaceEntry(blacksmith, 'enderio:item_alloy_ingot:2', metaitem('nomilabs:ingotVibrantAlloy'), 0.2f)
}
