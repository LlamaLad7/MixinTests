package com.llamalad7.mixintests.tests.mixins.fabric.injector;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.tests.targets.ArrayArgumentTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@MixinTest(box = ArrayArgumentTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6", shouldFail = true)
public class CoerceInvalidArray {
    @Mixin(ArrayArgumentTarget.class)
    static class TheMixin {
        @Inject(method = "process", at = @At("HEAD"))
        private void process(String arg, @Coerce Integer[][] array, CallbackInfoReturnable<String> cir) {
        }
    }
}
