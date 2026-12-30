package com.llamalad7.mixintests.tests.targets;

import com.llamalad7.mixintests.harness.tests.TestBox;

import java.util.Arrays;

public class ExplicitDescriptorTarget extends TestBox {
    private static String staticField = "static";

    private String field;
    private String[][] arrayField = {{"array"}};
    private int number = 5;

    public ExplicitDescriptorTarget() {
        this("default", 1L);
    }

    private ExplicitDescriptorTarget(String field, long ignored) {
        this.field = field;
    }

    @Override
    protected void box() {
        print("target: " + this);
    }

    private String combine(String first, long number, String[][] others) {
        return first + "+" + number + "+" + Arrays.deepToString(others);
    }

    private static String staticMethod(String arg) {
        return "staticMethod(" + arg + ")";
    }

    private String overloaded(String arg) {
        return "string: " + arg;
    }

    private String overloaded(Integer arg) {
        return "integer: " + arg;
    }

    @Override
    public String toString() {
        return staticField + ", " + field + ", " + Arrays.deepToString(arrayField) + ", " + number;
    }
}
