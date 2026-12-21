package studio.stxrm.whydisconnect.client.mixin;

import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.network.DisconnectionDetails;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import studio.stxrm.whydisconnect.client.WhyDisconnectClient;

/**
 * Captures the reason shown by Minecraft's native disconnect screen.
 * This also covers connection/login failures (for example, an outdated server)
 * that happen before the player enters a world.
 */
@Mixin(DisconnectedScreen.class)
public abstract class DisconnectedScreenMixin {
    @Shadow @Final private DisconnectionDetails details;

    @Inject(method = "init", at = @At("TAIL"))
    private void whydisconnect$captureDisconnectReason(CallbackInfo ci) {
        if (this.details != null && this.details.reason() != null) {
            WhyDisconnectClient.captureDisconnect(this.details.reason().getString());
        }
    }
}
