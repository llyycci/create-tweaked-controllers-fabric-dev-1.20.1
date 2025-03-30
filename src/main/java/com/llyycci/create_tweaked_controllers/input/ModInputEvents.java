package com.llyycci.create_tweaked_controllers.input;

import com.llyycci.create_tweaked_controllers.controller.TweakedLinkedControllerClientHandler;

import io.github.fabricators_of_create.porting_lib.event.client.InteractEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.HitResult;

public class ModInputEvents{

	public static InteractionResult onUse(Minecraft mc, HitResult hit, InteractionHand hand){
		if (mc.screen != null)
			return InteractionResult.PASS;
		TweakedLinkedControllerClientHandler.deactivateInLectern();
		return InteractionResult.PASS;
	}

	public static void register(){
		InteractEvents.USE.register(ModInputEvents::onUse);
	}
}
