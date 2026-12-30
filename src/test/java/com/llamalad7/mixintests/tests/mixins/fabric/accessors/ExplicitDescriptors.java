package com.llamalad7.mixintests.tests.mixins.fabric.accessors;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.harness.tests.TestBox;
import com.llamalad7.mixintests.tests.targets.ExplicitDescriptorTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@MixinTest(box = ExplicitDescriptorTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6")
public class ExplicitDescriptors {
    @Mixin(ExplicitDescriptorTarget.class)
    static abstract class TheMixin extends TestBox {
        @Accessor("field:Ljava/lang/String;")
        abstract Object getField();

        @Accessor("field:Ljava/lang/String;")
        abstract void setField(Object value);

        @Accessor("staticField:Ljava/lang/String;")
        static Object getStaticField() {
            throw new AssertionError("Implemented via Mixin");
        }

        @Accessor("staticField:Ljava/lang/String;")
        static void setStaticField(CharSequence value) {
            throw new AssertionError("Implemented via Mixin");
        }

        @Accessor("arrayField:[[Ljava/lang/String;")
        abstract Object[] getArrayField();

        @Accessor("arrayField:[[Ljava/lang/String;")
        abstract void setArrayField(CharSequence[][] value);

        // Matching descriptors
        @Accessor("number:I")
        abstract int getNumber();

        @Accessor("number:I")
        abstract void setNumber(int value);

        @Invoker("combine(Ljava/lang/String;J[[Ljava/lang/String;)Ljava/lang/String;")
        abstract Object callCombine(Object first, long number, Object[] others);

        @Invoker("staticMethod(Ljava/lang/String;)Ljava/lang/String;")
        static CharSequence callStaticMethod(CharSequence arg) {
            throw new AssertionError("Implemented via Mixin");
        }

        @Invoker("<init>(Ljava/lang/String;J)V")
        static ExplicitDescriptorTarget create(Object field, long ignored) {
            throw new AssertionError("Implemented via Mixin");
        }

        @Inject(method = "box", at = @At("HEAD"))
        private void box(CallbackInfo ci) {
            print("field: " + getField());
            print("static: " + getStaticField());
            print("array: " + ((Object[]) getArrayField()[0])[0]);
            print("number: " + getNumber());
            print("combine: " + callCombine(getField(), 7L, getArrayField()));
            print("staticMethod: " + callStaticMethod("arg"));
            print("create: " + create("created", 1L));

            setField("new");
            setStaticField("newStatic");
            setArrayField(new String[][]{{"newArray"}});
            setNumber(getNumber() + 1);

            try {
                setField(1);
            } catch (ClassCastException e) {
                print("ClassCastException");
            }
        }
    }
}
