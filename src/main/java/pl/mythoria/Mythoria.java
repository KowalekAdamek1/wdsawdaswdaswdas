package pl.mythoria;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Mythoria bootstrap. Content registration is intentionally kept in small,
 * separate classes so gameplay systems can be expanded without one giant file.
 */
public final class Mythoria implements ModInitializer {
    public static final String MOD_ID = "mythoria";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item BLOODSTEEL_INGOT = register("bloodsteel_ingot",
            new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final Item DUSK_CRYSTAL = register("dusk_crystal",
            new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final Item DEMON_HEART = register("demon_heart",
            new Item(new Item.Properties().rarity(Rarity.EPIC)));
    public static final Item DRAGON_RELIC = register("dragon_relic",
            new Item(new Item.Properties().rarity(Rarity.EPIC)));
    public static final Item ASHEN_TOME = register("ashen_tome",
            new GuideBookItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    private static Item register(String path, Item item) {
        return Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MOD_ID, path), item);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Mythoria: Lost Realms awakens. The old kingdoms are not at rest.");
    }
}
