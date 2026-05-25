package com.nitorcreations.predicates;

import java.util.Arrays;
import java.util.function.Predicate;
import static com.nitorcreations.predicates.NPredicates.*;
import static com.nitorcreations.streams.NStreams.asStream;
import static java.util.Arrays.asList;

public final class NCollectionPredicates {

    private NCollectionPredicates() {
        /**
         * prevent instantiation
         */
    }

    /**
     * Checks that the iterable is non-null and not empty
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    public static <T, S extends Iterable<T>> Predicate<S> notEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and empty
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    public static <T, S extends Iterable<T>> Predicate<S> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and contains target element (comparison by {@code #equals})
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    public static <T, S extends Iterable<T>> Predicate<S> contains(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and contains all of the target elements (comparison by {@code #equals})
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    @SafeVarargs
    public static <T, S extends Iterable<T>> Predicate<S> containsAll(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and contains all of the target elements (comparison by {@code #equals})
     * @param elements
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    public static <T, S extends Iterable<T>> Predicate<S> containsAll(Iterable<T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and contains any of the target elements (comparison by {@code #equals})
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    @SafeVarargs
    public static <T, S extends Iterable<T>> Predicate<S> containsAny(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and contains any of the target elements (comparison by {@code #equals})
     * @param elements
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    public static <T, S extends Iterable<T>> Predicate<S> containsAny(Iterable<T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and does not contain the target element (comparison by {@code #equals})
     * @param element the element
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    public static <T, S extends Iterable<T>> Predicate<S> doesNotContain(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and contains none of target elements
     * @param elements elements
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    @SafeVarargs
    public static <T, S extends Iterable<T>> Predicate<S> doesNotContainAnyOf(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the iterable is non-null and contains none of target elements
     * @param elements elements
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    public static <T, S extends Iterable<T>> Predicate<S> doesNotContainAnyOf(Iterable<T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that iterable is non-null and does not contain all of the target elements. Will return {@code true} if some of the elements are present
     *
     * @param elements elements to find
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    @SafeVarargs
    public static <T, S extends Iterable<T>> Predicate<S> doesNotContainAllOf(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that iterable is non-null and does not contain all of the target elements. Will return {@code true} if some of the elements are present
     *
     * @param elements
     * @param <T> type of an element
     * @param <S> type of the iterable
     * @return predicate
     */
    public static <T, S extends Iterable<T>> Predicate<S> doesNotContainAllOf(Iterable<T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
