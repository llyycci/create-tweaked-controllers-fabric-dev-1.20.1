package com.llyycci.create_tweaked_controllers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llyycci.create_tweaked_controllers.input.MouseCursorHandler;

import net.minecraft.client.MouseHandler;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {

	/**
	 * Fabric equivalent of Forge's InputEvent.MouseScrollingEvent (global scroll event).
	 * Intercepts MouseHandler.onScroll before any processing occurs.
	 */
	@Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
	private void onScroll(long windowPointer, double horizontal, double vertical, CallbackInfo ci) {
		MouseCursorHandler.AddScrollDelta(vertical);
		if (MouseCursorHandler.ShouldCancelScroll()) {
			ci.cancel();
		}
	}
}
