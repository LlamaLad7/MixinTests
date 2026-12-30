package com.llamalad7.mixintests.tests.targets;

import com.llamalad7.mixintests.harness.tests.TestBox;

import java.util.Arrays;

public class ArrayArgumentTarget extends TestBox {
    @Override
    protected void box() {
        print(process("arg", new String[][]{{"element"}}));
        print(processPrimitives(new int[][]{{1, 2}}));
    }

    private String process(String arg, String[][] array) {
        return arg + ", " + Arrays.deepToString(array);
    }

    private String processPrimitives(int[][] array) {
        return Arrays.deepToString(array);
    }
}
