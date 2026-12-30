package com.llamalad7.mixintests.tests.mixins.fabric.injector;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.harness.tests.TestBox;
import com.llamalad7.mixintests.tests.targets.ArrayArgumentTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.Serializable;
import java.util.Arrays;

@MixinTest(box = ArrayArgumentTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6")
public class CoerceArrays {
    @Mixin(ArrayArgumentTarget.class)
    static abstract class TheMixin extends TestBox {
        @Inject(method = "process", at = @At("HEAD"))
        private void injectObject(@Coerce Object arg, @Coerce Object array, CallbackInfoReturnable<String> cir) {
            print("injectObject: " + arg + ", " + Arrays.deepToString((Object[]) array));
        }

        @Inject(method = "process", at = @At("HEAD"))
        private void injectSmallerArray(@Coerce CharSequence arg, @Coerce Serializable[] array, CallbackInfoReturnable<String> cir) {
            print("injectSmallerArray: " + arg + ", " + Arrays.deepToString(array));
        }

        @Inject(method = "process", at = @At("HEAD"))
        private void injectSameSizeArray(String arg, @Coerce CharSequence[][] array, CallbackInfoReturnable<String> cir) {
            print("injectSameSizeArray: " + arg + ", " + Arrays.deepToString(array));
        }

        @Inject(method = "processPrimitives", at = @At("HEAD"))
        private void injectPrimitiveArray(@Coerce Object[] array, CallbackInfoReturnable<String> cir) {
            print("injectPrimitiveArray: " + Arrays.deepToString(array));
        }

        @Redirect(method = "process", at = @At(value = "INVOKE", target = "Ljava/util/Arrays;deepToString([Ljava/lang/Object;)Ljava/lang/String;"))
        private String redirect(@Coerce Object redirectedArray, String arg, @Coerce Object[] array) {
            print("redirect: " + Arrays.deepToString((Object[]) redirectedArray) + ", " + arg + ", " + Arrays.deepToString(array));
            return "redirected";
        }
    }
}
