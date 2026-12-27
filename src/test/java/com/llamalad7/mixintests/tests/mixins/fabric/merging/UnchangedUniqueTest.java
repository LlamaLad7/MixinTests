package com.llamalad7.mixintests.tests.mixins.fabric.merging;

import com.llamalad7.mixintests.ap.annotations.Config;
import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.tests.targets.UniqueTarget;
import org.spongepowered.asm.mixin.FabricUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/**
 * Ensure that non-colliding @Unique members are not renamed before compat level 0.17.6
 */
@MixinTest(box = UniqueTarget.class)
public class UnchangedUniqueTest {
    @Config(fabricCompat = FabricUtil.COMPATIBILITY_0_17_4)
    @Mixin(UniqueTarget.class)
    static class TheMixin {
        @Unique
        private Void myField;
        @Unique
        private void myMethod() {

        }
    }
}
