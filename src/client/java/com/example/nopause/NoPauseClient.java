package com.example.nopause;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class NoPauseClient implements ClientModInitializer {
	public static final KeyMapping CLICK_KEY = new KeyMapping(
			"key.nopause.click", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_KP_MULTIPLY, "key.categories.misc");

	@Override
	public void onInitializeClient() {
		KeyBindingHelper.registerKeyBinding(CLICK_KEY);
	}
}
