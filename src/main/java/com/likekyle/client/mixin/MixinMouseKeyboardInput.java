package com.likekyle.client.mixin;

import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class MixinMouseKeyboardInput {
    @Inject(method = "tick", at = @At("HEAD"))
    private void onKeyboardTick(CallbackInfo ci) {
        // Handle key input
    }
}
