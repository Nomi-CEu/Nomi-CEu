// SIDE: CLIENT
// ^, JEI Ordering affects Client Only

package post.main.mod.jei

import static com.nomiceu.nomilabs.gregtech.jei.RecipeIndex.*
import static post.classes.Common.*

import gregtech.api.GregTechAPI
import gregtech.api.unification.OreDictUnifier
import gregtech.api.unification.material.info.MaterialFlags
import gregtech.api.unification.material.properties.PropertyKey
import gregtech.api.unification.ore.OrePrefix

/*
 * This file reorders extractor recycling recipes for fluids in JEI; placing the ingot and block recipes first for easy access.
 */
for (var material : GregTechAPI.materialManager.registeredMaterials) {
    if (!material.hasProperty(PropertyKey.INGOT)) continue

    // Magnetic materials handled with their parent
    if (material.hasFlag(MaterialFlags.IS_MAGNETIC)) {
        GRS_LOG.info("Skipping material ${material.unlocalizedName} for separate magnetic material handling")
        continue
    }

    var ingotRecipe = mods.gregtech.extractor.find([OreDictUnifier.get(OrePrefix.ingot, material)], null)

    // Materials without fluids
    if (ingotRecipe == null) continue

    var baseIdx = findRecipeIndicesByOutput(ingotRecipe).get(0)

    getRecipeIndex(ingotRecipe).toBefore(baseIdx).secondaryIdx = -4

    var blockRecipe = mods.gregtech.extractor.find([OreDictUnifier.get(OrePrefix.block, material)], null)
    getRecipeIndex(blockRecipe).toBefore(baseIdx).secondaryIdx = -3

    var magneticMaterial = material.getProperty(PropertyKey.INGOT).magneticMaterial
    if (magneticMaterial == null) continue

    GRS_LOG.info("Handling magnetic material ${magneticMaterial.unlocalizedName} from base material ${material.unlocalizedName}")

    var magneticIngotRecipe = mods.gregtech.extractor.find([OreDictUnifier.get(OrePrefix.ingot, magneticMaterial)], null)
    getRecipeIndex(magneticIngotRecipe).toBefore(baseIdx).secondaryIdx = -2

    var magneticBlockRecipe = mods.gregtech.extractor.find([OreDictUnifier.get(OrePrefix.block, magneticMaterial)], null)
    getRecipeIndex(magneticBlockRecipe).toBefore(baseIdx).secondaryIdx = -1
}
