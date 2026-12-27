package com.llamalad7.mixintests.tests.mixins.fabric.merging;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.tests.targets.UniqueTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/**
 * Ensure that unique members are always renamed
 */
@MixinTest(box = UniqueTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6")
public class RenamedUniqueTest {
    @Mixin(UniqueTarget.class)
    static class TheMixin {
        @Unique
        private Void myField;
        @Unique
        private void myMethod() {

        }
    }
}
