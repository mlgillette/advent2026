package com.mlgillette.advent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

import com.mlgillette.advent.common.Common;

public class DayOne {

    public static void main(String[] args) throws IOException {

        List<String> inputLines = Files.readAllLines(Path.of("data/DayOneInput.txt"));
        List<Integer> input =
                inputLines.stream().map(Integer::parseInt).collect(Collectors.toList());

        List<Integer> mostCommon = Common.threeMostCommon(input, (a, b) -> a.count() - b.count());
        List<Integer> leastCommon = Common.threeMostCommon(input, (a, b) -> b.count() - a.count());
        int mostProduct = 1;
        for (Integer x : mostCommon) {
            mostProduct = mostProduct * x;
        }

        int leastProduct = 1;
        for (Integer x : leastCommon) {
            leastProduct = leastProduct * x;
        }

        System.out.println(String.format("Most common: %d, Least common: %d", mostProduct, leastProduct));
    }
}
