package post.main.mod

import com.nomiceu.nomilabs.gregtech.jei.RecipeIndex

import static com.nomiceu.nomilabs.gregtech.jei.RecipeIndex.*
import static gregtech.api.GTValues.*
import static post.classes.Common.*

import com.nomiceu.nomilabs.groovy.ChangeRecipeBuilder
import net.minecraft.item.ItemStack

/* Cleanup EIO Glasses in JEI, removing the dyed versions of each variant of glass
 * Since we are lazy, remove all, then add back the original
 */
for (var stack in eioGlasses) {
    mods.jei.ingredient.hide(new ItemStack(stack.item, 1, Short.MAX_VALUE))
    mods.jei.ingredient.add(stack.copy())
}

// ME Conduit - Crafting Table
crafting.shapedBuilder()
    .output(item('enderio:item_me_conduit'))
    .matrix('BBB', 'PPP', 'BBB')
    .key('B', ore('itemConduitBinder'))
    .key('P', item('appliedenergistics2:part', 36))
    .replace().register()

// ME Conduit
mods.gregtech.assembler.recipeBuilder()
    .inputs(item('appliedenergistics2:part', 36) * 3, item('enderio:item_material', 4) * 6)
    .outputs(item('enderio:item_me_conduit') * 2)
    .duration(100).EUt(VHA[LV])
    .buildAndRegister()

// Dense ME Conduit - Assembler
mods.gregtech.assembler.recipeBuilder()
    .inputs(item('enderio:item_me_conduit') * 4, ore('itemConduitBinder') * 5)
    .outputs(item('enderio:item_me_conduit', 1) * 2)
    .duration(80).EUt(VHA[LV])
    .buildAndRegister()

// Replace the 'old' Glowstone nano particles with the 'not old' one
// Not really serving any purpose, but removing the need for two items that do the same thing
mods.jei.ingredient.hide(item('enderio:block_holy_fog'))
mods.gregtech.macerator.changeByOutput([item('enderio:block_holy_fog')], null)
    .forEach { ChangeRecipeBuilder b ->
        b.changeEachOutput { item('enderio:block_holier_fog') }
            .replaceAndRegister()
    }

// Fix Reaper Enchanter Recipe
mods.enderio.enchanter.remove(enchantment('draconicevolution:enchant_reaper'))
mods.enderio.enchanter.recipeBuilder()
    .enchantment(enchantment('draconicevolution:enchant_reaper'))
    .input(ore('blockDraconium'))
    .amountPerLevel(12)
    .xpCostMultiplier(1)
    .register()

// EIO Alloys
var addAlloyRecipes = { ing1Opts, ing2Opts, output, duration, EUt ->
    // Use a constant index to order by insertion order and prevent multiple findByOutputs
    var lowestIdx = findRecipeIndicesByOutput(mods.gregtech.alloy_smelter, [output], null).get(0)
    for (var ing2 : ing2Opts) {
        for (var ing1 : ing1Opts) {
            mods.gregtech.alloy_smelter.recipeBuilder()
                .inputs(ing1, ing2)
                .outputs(output)
                .setIdx { RecipeIndex idx -> idx.toBefore(lowestIdx) }
                .duration(duration).EUt(EUt)
                .buildAndRegister()
        }
    }
}

// Conductive Iron
addAlloyRecipes(
    [item('minecraft:iron_ingot'), metaitem('dustIron')],
    [item('minecraft:redstone')],
    metaitem('nomilabs:ingotConductiveIron'),
    150, VH[LV],
)

// Pulsating Iron
addAlloyRecipes(
    [item('minecraft:iron_ingot'), metaitem('dustIron')],
    [ore('dustPulsating')],
    metaitem('nomilabs:ingotPulsatingIron'),
    150, VH[LV],
)

// Electrical Steel
addAlloyRecipes(
    [metaitem('ingotSteel'), metaitem('dustSteel')],
    [metaitem('dustSilicon')],
    metaitem('nomilabs:ingotElectricalSteel'),
    120, VH[LV],
)

// Dark Steel
addAlloyRecipes(
    [metaitem('ingotSteel'), metaitem('dustSteel')],
    [item('minecraft:obsidian'), metaitem('dustObsidian'), item('actuallyadditions:item_crystal', 3)],
    metaitem('nomilabs:ingotDarkSteel'),
    240, VH[LV],
)

// End Steel
addAlloyRecipes(
    [metaitem('nomilabs:ingotDarkSteel'), metaitem('nomilabs:dustDarkSteel')],
    [item('minecraft:end_stone'), ore('dustEndstone')],
    metaitem('nomilabs:ingotEndSteel'),
    300, VA[MV],
)

// Soularium
addAlloyRecipes(
    [item('minecraft:gold_ingot'), metaitem('dustGold')],
    [item('minecraft:soul_sand')],
    metaitem('nomilabs:ingotSoularium'),
    120, VH[LV],
)
