
package pl.mythoria;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Mythoria implements ModInitializer {

    public static final String MOD_ID = "mythoria";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item BLOODSTEEL_INGOT = register(
            "bloodsteel_ingot",
            new Item.Properties().rarity(Rarity.UNCOMMON)
    );

    public static final Item DUSK_CRYSTAL = register(
            "dusk_crystal",
            new Item.Properties().rarity(Rarity.RARE)
    );

    public static final Item DEMON_HEART = register(
            "demon_heart",
            new Item.Properties().rarity(Rarity.EPIC)
    );

    public static final Item DRAGON_RELIC = register(
            "dragon_relic",
            new Item.Properties().rarity(Rarity.EPIC)
    );

    public static final Item ASHEN_TOME = register(
            "ashen_tome",
            new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.UNCOMMON),
            GuideBookItem::new
    );

    private static Item register(String name, Item.Properties properties) {
        return register(name, properties, Item::new);
    }

    private static Item register(
            String name,
            Item.Properties properties,
            java.util.function.Function<Item.Properties, Item> factory
    ) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(MOD_ID, name)
        );

        Item item = factory.apply(properties.setId(key));

        Registry.register(BuiltInRegistries.ITEM, key, item);

        return item;
    }

    @Override
    public void onInitialize() {
        LOGGER.info("==================================");
        LOGGER.info(" MYTHORIA: LOST REALMS");
        LOGGER.info(" The old kingdoms awaken...");
        LOGGER.info("==================================");
    }
}
