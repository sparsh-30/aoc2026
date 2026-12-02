package org.example;

import org.example.days.Day1;

import java.util.Map;
import java.util.function.Supplier;

public class DaysFactory {
    private static final Map<Integer, Supplier<DayTemplate>> DAYS = Map.of(
            1, Day1::new
    );

    public static DayTemplate getDay(int day) {
        Supplier<DayTemplate> supplier = DAYS.get(day);

        if (supplier == null) {
            throw new IllegalArgumentException("Invalid day: " + day);
        }

        return supplier.get();
    }
}
