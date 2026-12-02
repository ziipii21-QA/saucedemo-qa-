package com.saucedemo.tests;

import com.saucedemo.utils.SortUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * בדיקות יחידה ל-SortUtils. רצות בלי דפדפן (לא יורשות מ-BaseTest).
 */
public class SortUtilsTest {

    @Test
    public void ascendingList_isSortedAscending() {
        List<Double> prices = Arrays.asList(7.99, 9.99, 15.99, 49.99);
        Assert.assertTrue(SortUtils.isSorted(prices, true));
    }

    @Test
    public void ascendingList_isNotSortedDescending() {
        List<Double> prices = Arrays.asList(7.99, 9.99, 15.99, 49.99);
        Assert.assertFalse(SortUtils.isSorted(prices, false));
    }

    @Test
    public void descendingList_isSortedDescending() {
        List<Double> prices = Arrays.asList(49.99, 15.99, 9.99, 7.99);
        Assert.assertTrue(SortUtils.isSorted(prices, false));
    }

    @Test
    public void unsortedList_isNotSortedInEitherDirection() {
        List<Double> prices = Arrays.asList(9.99, 7.99, 49.99, 15.99);
        Assert.assertFalse(SortUtils.isSorted(prices, true));
        Assert.assertFalse(SortUtils.isSorted(prices, false));
    }

    @Test
    public void equalValues_areSortedInBothDirections() {
        List<Double> prices = Arrays.asList(15.99, 15.99, 15.99);
        Assert.assertTrue(SortUtils.isSorted(prices, true));
        Assert.assertTrue(SortUtils.isSorted(prices, false));
    }

    @Test
    public void emptyList_isSorted() {
        Assert.assertTrue(SortUtils.isSorted(Collections.emptyList(), true));
    }

    @Test
    public void singleElement_isSorted() {
        Assert.assertTrue(SortUtils.isSorted(Collections.singletonList(9.99), false));
    }

    @Test
    public void onlyLastPairOutOfOrder_isNotSorted() {
        // מוודא שהבדיקה עוברת על כל הרשימה, לא רק על ההתחלה
        List<Double> prices = Arrays.asList(7.99, 9.99, 15.99, 8.99);
        Assert.assertFalse(SortUtils.isSorted(prices, true));
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void nullList_throwsException() {
        SortUtils.isSorted(null, true);
    }
}