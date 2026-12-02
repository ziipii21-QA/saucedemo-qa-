package com.saucedemo.utils;

import java.util.List;

public final class SortUtils {

    private SortUtils() {
    }

    /**
     * בודקת אם רשימת מחירים ממוינת.
     *
     * @param prices    רשימת המחירים
     * @param ascending true = סדר עולה, false = סדר יורד
     * @return true אם הרשימה ממוינת בכיוון המבוקש (ערכים שווים מותרים)
     */
    public static boolean isSorted(List<Double> prices, boolean ascending) {
        if (prices == null) {
            throw new IllegalArgumentException("prices must not be null");
        }
        for (int i = 0; i < prices.size() - 1; i++) {
            int cmp = Double.compare(prices.get(i), prices.get(i + 1));
            if (ascending && cmp > 0) {
                return false;
            }
            if (!ascending && cmp < 0) {
                return false;
            }
        }
        return true;
    }
}