package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 4). */
public final class WeatherStats {

    private WeatherStats() {
    }

    public static int count(List<Weather> items) {
        return items == null ? 0 : items.size();
    }
}
