package com.llyycci.create_tweaked_controllers;

import com.llyycci.create_tweaked_controllers.controller.TweakedLinkedControllerClientHandler;

import com.llyycci.create_tweaked_controllers.gui.ModMainConfigButton;
import com.llyycci.create_tweaked_controllers.input.MouseCursorHandler;

import com.simibubi.create.foundation.item.TooltipModifier;
import com.simibubi.create.infrastructure.config.AllConfigs;

import io.github.fabricators_of_create.porting_lib.event.client.RenderTickStartCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.event.Event;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class ModClientEvents {

	public static void onTickStart(Minecraft client){
		TweakedLinkedControllerClientHandler.tick();
	}

	public static void onRenderTick() {
		if (!isGameActive())
			return;
		MouseCursorHandler.CancelPlayerTurn();
	}
	protected static boolean isGameActive() {
		return !(Minecraft.getInstance().level == null || Minecraft.getInstance().player == null);
	}
	public static void register() {
		ClientTickEvents.START_CLIENT_TICK.register(ModClientEvents::onTickStart);
		RenderTickStartCallback.EVENT.register(ModClientEvents::onRenderTick);

		// Fabric equivalent of Forge's ScreenEvent.MouseScrolled.Pre (screen-specific scroll event)
		// AddScrollDelta is already called in MouseHandlerMixin.onScroll (global path),
		// so we only handle cancellation here to prevent screen from processing the scroll.
		ScreenEvents.BEFORE_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
			ScreenMouseEvents.allowMouseScroll(screen).register((scr, mouseX, mouseY, horizontalAmount, verticalAmount) -> {
				return !MouseCursorHandler.ShouldCancelScroll();
			});
		});

		// we need to add our config button after mod menu, so we register our event with a phase that comes later
		//从ClientEvents抄的，可能有bug↓
		ResourceLocation latePhase = Create_Tweaked_Controllers.asResource("late");
		ScreenEvents.AFTER_INIT.addPhaseOrdering(Event.DEFAULT_PHASE, latePhase);
		ScreenEvents.AFTER_INIT.register(latePhase, ModMainConfigButton.OpenConfigButtonHandler::onGuiInit);
	}


}
