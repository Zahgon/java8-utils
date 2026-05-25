package com.nitorcreations.predicates;

import java.util.function.Predicate;

public final class NComparablePredicates {

    private NComparablePredicates() {
        /**
         * prevent instantiation
         */
    }

    /**
     * Matches when target is less than {@code other}
     * @param other the number to compare to
     * @param <T> type of comparables
     * @return predicate
     */
    public static <T> Predicate<Comparable<T>> lt(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches when target is less than or equal to {@code other}
     * @param other the number to compare to
     * @param <T> type of comparables
     * @return predicate
     */
    public static <T> Predicate<Comparable<T>> lte(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches when target is less than {@code other}
     * @param other the number to compare to
     * @param <T> type of comparables
     * @return predicate
     */
    public static <T> Predicate<Comparable<T>> lessThan(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches when target is less than or equal to {@code other}
     * @param other the number to compare to
     * @param <T> type of comparables
     * @return predicate
     */
    public static <T> Predicate<Comparable<T>> lessThanOrEqualTo(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches when target is greater than {@code other}
     * @param other the number to compare to
     * @param <T> type of comparables
     * @return predicate
     */
    public static <T> Predicate<Comparable<T>> gt(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches when target is greater than or equal to {@code other}
     * @param other the number to compare to
     * @param <T> type of comparables
     * @return predicate
     */
    public static <T> Predicate<Comparable<T>> gte(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches when target is greater than {@code other}
     * @param other the number to compare to
     * @param <T> type of comparables
     * @return predicate
     */
    public static <T> Predicate<Comparable<T>> greaterThan(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches when target is greater than or equal to {@code other}
     * @param other the number to compare to
     * @param <T> type of comparables
     * @return predicate
     */
    public static <T> Predicate<Comparable<T>> greaterThanOrEqualTo(T other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
