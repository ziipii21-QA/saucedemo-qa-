package com.saucedemo.utils;

import java.math.BigDecimal;

public final class PriceUtils {

    private PriceUtils() {
    }

    /**
     * ממיר טקסט של מחיר למספר מדויק.
     * דוגמאות: "$29.99" → 29.99,  "Item total: $7.99" → 7.99,  "Tax: $0.64" → 0.64
     */
    public static BigDecimal parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("price text must not be null");
        }
        int dollarIndex = text.indexOf('$');
        if (dollarIndex < 0) {
            throw new IllegalArgumentException("No '$' found in: " + text);
        }
        return new BigDecimal(text.substring(dollarIndex + 1).trim());
    }
}