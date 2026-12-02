package org.example.days;

import org.example.DayTemplate;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day1 extends DayTemplate {

    public Day1(){
        super(1);
    }

    @Override
    public void part1() {

        Map<Integer, Integer> freq = new HashMap<>();

        try (BufferedReader bufferedReader = getInputReader()) {

            String temp;

            while ((temp = bufferedReader.readLine()) != null) {
                Integer num = Integer.parseInt(temp);
                freq.put(num, freq.getOrDefault(num,0)+1);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        Map<Integer, Integer> sortedByValue = freq.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        List<Map.Entry<Integer, Integer>> lastThree = sortedByValue.entrySet()
                .stream()
                .skip(Math.max(0, sortedByValue.size() - 3))
                .collect(Collectors.toList());

        long ans = 1;
        for (Map.Entry<Integer, Integer> entry : lastThree) {
            ans *= entry.getKey();
        }

        System.out.println(ans);

    }

    @Override
    public void part2() {
        Map<Integer, Integer> freq = new HashMap<>();

        try (BufferedReader bufferedReader = getInputReader()) {

            String temp;

            while ((temp = bufferedReader.readLine()) != null) {
                Integer num = Integer.parseInt(temp);
                freq.put(num, freq.getOrDefault(num,0)+1);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        Map<Integer, Integer> sortedByValue = freq.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        List<Map.Entry<Integer, Integer>> firstThree = sortedByValue.entrySet()
                .stream()
                .limit(3)
                .collect(Collectors.toList());

        long ans = 1;
        for (Map.Entry<Integer, Integer> entry : firstThree) {
            ans *= entry.getKey();
        }

        System.out.println(ans);
    }
}
