package com.accbdd.aqua_vitae.datagen;

import com.accbdd.aqua_vitae.api.BrewingIngredient;
import com.accbdd.aqua_vitae.api.Flavor;
import com.accbdd.aqua_vitae.datagen.builtin.BuiltInFlavors;
import com.accbdd.aqua_vitae.datagen.builtin.BuiltInIngredients;
import com.accbdd.aqua_vitae.registry.ModBlocks;
import com.accbdd.aqua_vitae.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.Map;
import java.util.function.Supplier;

import static com.accbdd.aqua_vitae.AquaVitae.MODID;

public class LanguageGenerator extends LanguageProvider {
    public LanguageGenerator(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        add("item_group." + MODID, "Aqua Vitae");
        add("block.aqua_vitae.wort", "Wort");
        add("config.jade.plugin_aqua_vitae.pot_still", "Pot Still");

        addFluidSet("Aqua Vitae", ModBlocks.AQUA_VITAE, ModItems.AQUA_VITAE_BUCKET);

        addBlock(ModBlocks.OAK_KEG, "Oak Keg");
        addBlock(ModBlocks.SPRUCE_KEG, "Spruce Keg");
        addBlock(ModBlocks.BIRCH_KEG, "Birch Keg");
        addBlock(ModBlocks.JUNGLE_KEG, "Jungle Keg");
        addBlock(ModBlocks.ACACIA_KEG, "Acacia Keg");
        addBlock(ModBlocks.DARK_OAK_KEG, "Dark Oak Keg");
        addBlock(ModBlocks.CRIMSON_KEG, "Crimson Keg");
        addBlock(ModBlocks.WARPED_KEG, "Warped Keg");
        addBlock(ModBlocks.CRUSHING_TUB, "Crushing Tub");
        addBlock(ModBlocks.POT_STILL, "Pot Still");
        addBlock(ModBlocks.MALT_KILN, "Malt Kiln");
        addBlock(ModBlocks.MASH_TUN, "Mash Tun");
        addBlock(ModBlocks.FERMENTER, "Fermenter");

        addItem(ModItems.TANKARD, "Tankard");
        addItem(ModItems.SHOOTER, "Shooter");
        addItem(ModItems.FLUTE_GLASS, "Flute Glass");
        addItem(ModItems.HIGHBALL_GLASS, "Highball Glass");
        addItem(ModItems.ROCKS_GLASS, "Rocks Glass");
        addItem(ModItems.WINE_GLASS, "Wine Glass");
        addItem(ModItems.COCKTAIL_GLASS, "Cocktail Glass");
        addItem(ModItems.COPPER_MUG, "Copper Mug");
        addItem(ModItems.METER, "Meter");
        addItem(ModItems.BREW_BUCKET, "Brew Bucket");
        addItem(ModItems.MALT, "Malt");
        addItem(ModItems.BREWMASTER_MONOCLE, "Brewmaster's Monocle");
        addItem(ModItems.BREATHALYZER, "Breathalyzer");

        addIngredient(BuiltInIngredients.APPLE, "Apple");
        addIngredient(BuiltInIngredients.HONEY, "Honey");
        addIngredient(BuiltInIngredients.NETHER_WART, "Nether Wart");
        addIngredient(BuiltInIngredients.SWEET_BERRY, "Sweet Berry");
        addIngredient(BuiltInIngredients.BROWN_MUSHROOM, "Brown Mushroom");
        addIngredient(BuiltInIngredients.RED_MUSHROOM, "Red Mushroom");
        addIngredient(BuiltInIngredients.CHORUS_FRUIT, "Chorus Fruit");
        addIngredient(BuiltInIngredients.CHORUS_FLOWER, "Chorus Flower");
        addIngredient(BuiltInIngredients.MELON, "Melon");
        addIngredient(BuiltInIngredients.PUMPKIN, "Pumpkin");
        addIngredient(BuiltInIngredients.CARROT, "Carrot");
        addIngredient(BuiltInIngredients.POTATO, "Potato");
        addIngredient(BuiltInIngredients.BEETROOT, "Beetroot");
        addIngredient(BuiltInIngredients.WHEAT, "Wheat");
        addIngredient(BuiltInIngredients.SUGAR, "Sugar");
        addIngredient(BuiltInIngredients.WHITE_DYE, "White Dye");
        addIngredient(BuiltInIngredients.LIGHT_GRAY_DYE, "Light Gray Dye");
        addIngredient(BuiltInIngredients.GRAY_DYE, "Gray Dye");
        addIngredient(BuiltInIngredients.BLACK_DYE, "Black Dye");
        addIngredient(BuiltInIngredients.BROWN_DYE, "Brown Dye");
        addIngredient(BuiltInIngredients.RED_DYE, "Red Dye");
        addIngredient(BuiltInIngredients.ORANGE_DYE, "Orange Dye");
        addIngredient(BuiltInIngredients.YELLOW_DYE, "Yellow Dye");
        addIngredient(BuiltInIngredients.LIME_DYE, "Lime Dye");
        addIngredient(BuiltInIngredients.GREEN_DYE, "Green Dye");
        addIngredient(BuiltInIngredients.CYAN_DYE, "Cyan Dye");
        addIngredient(BuiltInIngredients.LIGHT_BLUE_DYE, "Light Blue Dye");
        addIngredient(BuiltInIngredients.BLUE_DYE, "Blue Dye");
        addIngredient(BuiltInIngredients.PURPLE_DYE, "Purple Dye");
        addIngredient(BuiltInIngredients.MAGENTA_DYE, "Magenta Dye");
        addIngredient(BuiltInIngredients.PINK_DYE, "Pink Dye");

        addFlavor(BuiltInFlavors.BREADY, "Bready");
        addFlavor(BuiltInFlavors.FRUITY, "Fruity");
        addFlavor(BuiltInFlavors.LUMINOUS, "Luminous");
        addFlavor(BuiltInFlavors.FLORAL, "Floral");
        addFlavor(BuiltInFlavors.SULFURIC, "Sulfuric");
        addFlavor(BuiltInFlavors.EARTHY, "Earthy");
        addFlavor(BuiltInFlavors.FUNKY, "Funky");
        addFlavor(BuiltInFlavors.STARCHY, "Starchy");
        addFlavor(BuiltInFlavors.SOUR, "Sour");
        addFlavor(BuiltInFlavors.SWEET, "Sweet");
        addFlavor(BuiltInFlavors.CRISP, "Crisp");
        addFlavor(BuiltInFlavors.HEAVY, "Heavy");
        addFlavor(BuiltInFlavors.OZONE, "Ozone");
        addFlavor(BuiltInFlavors.WISPY, "Wispy");
        addFlavor(BuiltInFlavors.NUTTY, "Nutty");
        addFlavor(BuiltInFlavors.TOASTY, "Toasty");
        addFlavor(BuiltInFlavors.COCOA, "Cocoa");
        addFlavor(BuiltInFlavors.LICORICE, "Licorice");
        addFlavor(BuiltInFlavors.ACRID, "Acrid");

        addGrammar("container_of", "%1$s of %2$s");
        addGrammar("malt", "%1$s %2$s %3$s");
        addGrammar("fluid_amount", "%s mB");
        addGrammar("list_combine", "%s, ");
        addGrammar("label", "%1$s %2$s");
        addGrammar("parenthesis", "(%s)");
        addGrammar("list_item", "- %s");
        addGrammar("breathalyzer", "%1$s -> BAC: %2$s %3$s");

        addAlcoholName("generic", "Ferment");
        addAlcoholName("liquor", "Liquor");
        addAlcoholName("beer", "Beer");
        addAlcoholName("small_beer", "Small Beer");
        addAlcoholName("wort", "Wort");

        add("flavor.aqua_vitae.none", "None");
        add("flavor.aqua_vitae.label", "Flavors:");
        add("ingredient.aqua_vitae.roast.1", "Pale");
        add("ingredient.aqua_vitae.roast.2", "Amber");
        add("ingredient.aqua_vitae.roast.3", "Brown");
        add("ingredient.aqua_vitae.roast.4", "Chocolate");
        add("ingredient.aqua_vitae.roast.5", "Black");
        add("ingredient.aqua_vitae.no_ingredients", "The ingredient list has been lost...");
        add("ingredient.aqua_vitae.label", "Contains:");
        add("properties.aqua_vitae.sugar", "Sugar: %s");
        add("properties.aqua_vitae.starch", "Starch: %s");
        add("properties.aqua_vitae.diastatic_power", "DP: %s");
        add("properties.aqua_vitae.yeast", "Yeast: %1$s, Tolerance: %2$s");
        add("properties.aqua_vitae.color", "#%s");
        add("properties.aqua_vitae.abv", "%s ABV");
        add("properties.aqua_vitae.age", "Aged for %s days");
        add("properties.aqua_vitae.properties", "Hold %s for brewing properties.");
        add("properties.aqua_vitae.flavors", "Hold %s for flavors.");
        add("properties.aqua_vitae.ingredients", "Hold %s for ingredients.");
        add("key.categories.aqua_vitae", "Aqua Vitae");
        add("key.aqua_vitae.properties", "Show Fluid Properties");
        add("key.aqua_vitae.ingredients", "Show Ingredients");
        add("key.aqua_vitae.flavors", "Show Flavors");
        add("tooltip.aqua_vitae.heated", "Heated");
        add("tooltip.aqua_vitae.needs_heat", "Needs heat from below");
        add("effect.aqua_vitae.intoxicated", "Intoxicated");
        add("effect.aqua_vitae.hungover", "Hungover");
        add("death.attack.alcohol_poisoning", "%1$s heard the saxophones getting too loud");

    }

    private void addFluidSet(String name, Supplier<? extends LiquidBlock> block, Supplier<? extends BucketItem> bucket) {
        if (block != null) {
            addBlock(block, name);
        }
        if (bucket != null) {
            addItem(bucket, "Bucket of " + name);
        }
    }

    private void addIngredient(Map.Entry<ResourceKey<BrewingIngredient>, BrewingIngredient> ingredient, String name) {
        add("ingredient.aqua_vitae." + ingredient.getKey().location(), name);
    }

    private void addFlavor(Map.Entry<ResourceKey<Flavor>, Flavor> flavor, String name) {
        add("flavor.aqua_vitae." + flavor.getKey().location(), name);
    }

    private void addGrammar(String name, String text) {
        add("grammar.aqua_vitae." + name, text);
    }

    private void addAlcoholName(String name, String text) {
        add("name.aqua_vitae." + name, text);
    }
}
