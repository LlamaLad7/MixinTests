package com.llamalad7.mixintests.tests.mixins.fabric.merging;

import com.llamalad7.mixintests.ap.annotations.Config;
import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.tests.targets.UniqueTarget;
import org.spongepowered.asm.mixin.FabricUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@MixinTest(box = UniqueTarget.class)
public class UnchangedUniqueTest {
    @Config(fabricCompat = FabricUtil.COMPATIBILITY_0_17_5)
    @Mixin(UniqueTarget.class)
    static class TheMixin {
        @Unique
        private void myMethod() {

        }
    }
}
