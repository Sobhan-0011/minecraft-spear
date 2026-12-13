package de.spearswap;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public final class SpearDetector {
    /** Vanilla-Tag #minecraft:spears: alle Speer-Materialstufen. */
    private static final TagKey<Item> SPEARS = TagKey.of(RegistryKeys.ITEM, Identifier.ofVanilla("spears"));

    private SpearDetector() {
    }

    public static boolean isHoldingSpear(PlayerEntity player) {
        return player != null && !player.isSpectator() && isSpear(player.getMainHandStack());
    }

    /**
     * Verzauberungen (auch Lunge), Name, Haltbarkeit und Seltenheit spielen keine Rolle.
     * Der Komponenten-Check erfasst speerartige Items, die nicht im Tag stehen.
     * Der Dreizack hat diese Komponenten nicht und bleibt unberührt.
     */
    public static boolean isSpear(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        return stack.isIn(SPEARS)
                || (stack.contains(DataComponentTypes.KINETIC_WEAPON)
                && stack.contains(DataComponentTypes.PIERCING_WEAPON));
    }
}
