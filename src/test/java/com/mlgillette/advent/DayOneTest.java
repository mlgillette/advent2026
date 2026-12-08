package com.mlgillette.advent;

import static com.google.common.truth.Truth.assertThat;

import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

@RunWith(JUnit4.class)
public class DayOneTest {

    @Test
    public void threeMostCommon_returnsCorrect() throws IOException {

        List<Integer> input =
                ImmutableList.of(
                        57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43,
                        43, 76);
        List<Integer> result = DayOne.threeMostCommon(input);

        List<Integer> expected = ImmutableList.of(76, 57, 43);

        assertThat(result).containsExactlyElementsIn(expected);
    }
}
