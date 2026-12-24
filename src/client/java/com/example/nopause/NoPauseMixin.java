package com.example.nopause;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class NoPauseMixin {
	@Unique
	private boolean nopause$wasActive = true;

	@Unique
	private final RemoteClick nopause$remote = new RemoteClick();

	@Shadow
	private void startUseItem() {}

	@Inject(method = "tick", at = @At("HEAD"))
	private void nopause$tick(CallbackInfo ci) {
		Minecraft client = (Minecraft) (Object) this;
		// Stops the Game Menu opening when you switch windows
		client.options.pauseOnLostFocus = false;

		// When you come back, grab the mouse again if no screen is open
		boolean active = client.isWindowActive();
		if (active && !nopause$wasActive && client.screen == null) {
			client.mouseHandler.grabMouse();
		}
		nopause$wasActive = active;

		// Hotkey chosen in Options > Controls > Key Binds
		while (NoPauseClient.CLICK_KEY.consumeClick()) {
			if (client.screen == null) nopause$remote.send();
		}

		// The other window right-clicks once
		if (nopause$remote.received() && !active && client.player != null && client.screen == null) {
			startUseItem();
		}
	}
}
