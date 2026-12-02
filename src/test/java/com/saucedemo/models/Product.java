package com.saucedemo.models;

import java.math.BigDecimal;

/**
 * מוצר כפי שמוצג בעמוד המוצרים: שם ומחיר.
 */
public record Product(String name, BigDecimal price) {
}