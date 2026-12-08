package com.mlgillette.advent;


import static com.google.common.truth.Truth.assertThat;

import org.junit.Test;
import org.junit.runner.RunWith;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;

@RunWith(JUnitParamsRunner.class)
public class DayTwoTest {
   
    @Test
    @Parameters({
            "obbvb, 16",
            "roygbv, 11",
            "vbgyor, 30",
            "vvvvvv, 35"
    })
    public void runProgram_succeeds(String program, int steps) {
        int result = DayTwo.runProgram(program);

        assertThat(result).isEqualTo(steps);
    }

    @Test
    @Parameters({
        "vrvbvg, 33",
        "groovyyoyo, 55",
        "roygbvroygbvroygbv, 103"
    })
    public void sortedRun_succeeds(String program, int steps) {
        int result = DayTwo.sortedRun(program);

        assertThat(result).isEqualTo(steps);
    }
}
