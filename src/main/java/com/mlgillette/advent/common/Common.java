package com.mlgillette.advent.common;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class Common {

    public static List<Integer> threeMostCommon(List<Integer> ids, Comparator<IdCount> comparator) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int i : ids) {
            frequency.merge(i, 1, (a, b) -> a + b);
        }

        PriorityQueue<IdCount> mostCommon = new PriorityQueue<>(comparator);
        for (int key : frequency.keySet()) {
            int freq = frequency.get(key);
            IdCount val = IdCount.create(key, freq);
            if (mostCommon.size() < 3) {
                mostCommon.add(val);
            } else {
                mostCommon.add(val);
                mostCommon.poll();        
            }
        }

        List<Integer> result = mostCommon.stream().map(x -> x.id()).collect(Collectors.toList());
        return result;
    }
}
