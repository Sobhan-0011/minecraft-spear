package de.spearswap.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import de.spearswap.SpearDetector;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/**
 * handleInputEvents verarbeitet Angriff und Benutzen (Klick, Halten, Loslassen, Abbauen).
 * Jeder Zugriff dort auf attackKey liefert mit Speer useKey und umgekehrt.
 * Tastenbelegung und Menüs bleiben unverändert.
 */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow
    @Final
    public GameOptions options;

    @Shadow
    public ClientPlayerEntity player;

    @ModifyExpressionValue(
            method = "handleInputEvents",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/option/GameOptions;attackKey:Lnet/minecraft/client/option/KeyBinding;",
                    opcode = Opcodes.GETFIELD
            )
    )
    private KeyBinding spearswap$swapAttack(KeyBinding original) {
        return SpearDetector.isHoldingSpear(this.player) ? this.options.useKey : original;
    }

    @ModifyExpressionValue(
            method = "handleInputEvents",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/option/GameOptions;useKey:Lnet/minecraft/client/option/KeyBinding;",
                    opcode = Opcodes.GETFIELD
            )
    )
    private KeyBinding spearswap$swapUse(KeyBinding original) {
        return SpearDetector.isHoldingSpear(this.player) ? this.options.attackKey : original;
    }
}
