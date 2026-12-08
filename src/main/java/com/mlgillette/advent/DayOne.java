package com.mlgillette.advent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class DayOne {

    static class IdCount {
        public int id;
        public int count;

        public IdCount(int id, int count) {
            this.id = id;
            this.count = count;
        }
    }

    static List<Integer> threeMostCommon(List<Integer> ids) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int i : ids) {
            frequency.merge(i, 1, (a, b) -> a + b);
        }

        PriorityQueue<IdCount> mostCommon = new PriorityQueue<>((a, b) -> a.count - b.count);
        for (int key : frequency.keySet()) {
            int freq = frequency.get(key);
            IdCount val = new IdCount(key, freq);
            if (mostCommon.size() < 3) {
                mostCommon.add(val);
            } else {
                IdCount compare = mostCommon.peek();
                if (val.count > compare.count) {
                    mostCommon.poll();
                    mostCommon.add(val);
                }
            }
        }

        List<Integer> result = mostCommon.stream().map(x -> x.id).collect(Collectors.toList());
        return result;
    }

    public static void main(String[] args) throws IOException {

        List<String> inputLines = Files.readAllLines(Path.of("data/DayOneInput.txt"));
        List<Integer> input =
                inputLines.stream().map(Integer::parseInt).collect(Collectors.toList());

        List<Integer> mostCommon = threeMostCommon(input);

        int i = 1;
        for (Integer x : mostCommon) {
            i = i * x;
        }

        System.out.println(i);
    }
}
