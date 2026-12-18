package pl.mythoria;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * First-pass guide tome. It opens a written, localized introduction in chat;
 * later chapters will be moved into a custom client-side book screen.
 */
public final class GuideBookItem extends Item {
    public GuideBookItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            player.sendSystemMessage(Component.literal("§5§lMYTHORIA — KRONIKI UTRACONYCH KRÓLESTW"));
            player.sendSystemMessage(Component.literal("§7Witaj, wędrowcze. Ziemie te pamiętają czasy, gdy smoki władały niebem."));
            player.sendSystemMessage(Component.literal("§6I. §fZbieraj Bloodsteel i Dusk Crystal, by tworzyć relikty."));
            player.sendSystemMessage(Component.literal("§6II. §fSzukaj ruin, krypt i przeklętych twierdz."));
            player.sendSystemMessage(Component.literal("§6III. §fPokonuj strażników, zdobywaj klucze i przygotuj się na bossów."));
            player.sendSystemMessage(Component.literal("§8Nie każda skrzynia kryje skarb. Nie każdy głos należy do żywych."));
        }
        return InteractionResultHolder.success(stack);
    }
}
