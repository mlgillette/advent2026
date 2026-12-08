package com.mlgillette.advent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class DayTwo {
    static final String TRACK = "roygbv";

    static int runProgram(String program) {
        int steps = 0;
        int index = 0;
        for (char target : program.toCharArray()) {
            int next = TRACK.indexOf(target);
            if (next == index) {
                steps += 6;
            } else {
                int diff = (next - index + TRACK.length()) % TRACK.length();
                steps += diff;
            }
            index = next;
        }
        return steps;
    }

    static int sortedRun(String program) {
        Map<Character, Integer> frequency = new HashMap<>();
        for (char c: program.toCharArray()) {
            frequency.merge(c, 1, (a, b) -> a + b);
        }
        StringBuilder sb = new StringBuilder();
        // Create new string in TRACK order to maximize moves.
        for (int i = 6; i > 0; i--) {
            char c = TRACK.charAt(i % TRACK.length());
            int count = frequency.getOrDefault(c, 0);
            for (int j = 0; j < count; j++) {
                sb.append(c);
            }
        }
        String sorted = sb.toString();
        return runProgram(sorted);
    }


    
    public static void main(String[] args) throws IOException {
        String program = Files.readString(Path.of("data/DayTwoInput.txt"));
        int result = runProgram(program);
        System.out.println(result);

        int sortedResult = sortedRun(program);
        System.out.println(sortedResult);
    }
}
