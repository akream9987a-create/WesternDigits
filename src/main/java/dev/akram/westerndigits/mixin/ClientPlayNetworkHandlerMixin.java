package dev.akram.westerndigits.mixin;

import dev.akram.westerndigits.DigitConverter;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
    /**
     * Modify only outgoing slash commands. Normal chat uses sendChatMessage
     * and is deliberately left untouched.
     */
    @ModifyVariable(
            method = "sendChatCommand(Ljava/lang/String;)V",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private String westernDigits$normalizeCommand(String command) {
        return DigitConverter.toAsciiDigits(command);
    }
}
