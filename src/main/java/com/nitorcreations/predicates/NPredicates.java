/*
 * Copyright 2015- Nitor Creations Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */
package com.nitorcreations.predicates;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class NPredicates {

    private NPredicates() {
        /**
         * prevent instantiation
         */
    }

    /**
     * Predicate that checks if {@code value == x}
     * @param value the value to compare to
     * @param <T> type of value
     * @return predicate
     */
    public static <T> Predicate<T> is(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that checks {@code value.equals(x)}
     * @param value the value to compare to
     * @param <T> type of value
     * @return predicate
     */
    public static <T> Predicate<T> equalTo(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that inverts the result of target predicate.
     * @param predicate the predicate to invert
     * @param <T> type of value
     * @return predicate
     */
    public static <T> Predicate<T> not(Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that checks if {@code !(value == x)}
     * @param value the value to compare to
     * @param <T> type of value
     * @return predicate
     */
    public static <T> Predicate<T> not(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that checks if {@code !value.equalTo(x)}
     * @param value the value to compare to
     * @param <T> type of value
     * @return predicate
     */
    public static <T> Predicate<T> notEqualTo(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that checks if {@code x == null}
     * @param <T> type of value
     * @return predicate
     */
    public static <T> Predicate<T> isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that checks if {@code x != null}
     * @param <T> type of value
     * @return predicate
     */
    public static <T> Predicate<T> notNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that checks if {@code test} matches the result of {@code fn}
     * @param fn the fn that is applied to the element under test
     * @param test the predicate applied to the result of {@code fn}
     * @param <T> source type
     * @param <S> target type
     * @return predicate
     */
    public static <T, S> Predicate<T> having(Function<T, S> fn, Predicate<S> test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that checks if {@code value} is equal to the result of {@code fn}
     * @param fn the fn that is applied to the element under test
     * @param value the value to compare to
     * @param <T> source type
     * @param <S> target type
     * @return predicate
     */
    public static <T, S> Predicate<T> havingEqual(Function<T, S> fn, S value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shorthand for {@code having(fn, equalTo(true))}
     * @param fn the fn that is applied to the element under test
     * @param <T> source type
     * @return predicate
     * @see #having(Function, Predicate)
     * @see #equalTo(Object)
     */
    public static <T> Predicate<T> having(Function<T, Boolean> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shorthand for {@code having(fn, equalTo(false))}
     * @param fn the fn that is applied to the element under test
     * @param <T> source type
     * @return predicate
     * @see #having(Function, Predicate)
     * @see #equalTo(Object)
     */
    public static <T> Predicate<T> notHaving(Function<T, Boolean> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches all of target predicates. Similar to {@code p1.and(p2).and(p3)...}
     * @param preds predicates
     * @param <T> type of predicate
     * @return predicate
     */
    @SafeVarargs
    public static <T> Predicate<T> allOf(Predicate<T>... preds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Matches any of target predicates. Similar to {@code p1.or(p2).or(p3)...}
     * @param preds predicates
     * @param <T> type of predicate
     * @return predicate
     */
    @SafeVarargs
    public static <T> Predicate<T> anyOf(Predicate<T>... preds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> void arrayNotEmpty(T[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Empty list of predicates");
        }
    }

    /**
     * Predicate that always returns {@code true}
     * @param <T> type of predicate
     * @return predicate
     */
    public static <T> Predicate<T> always() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Predicate that always returns {@code false}
     * @param <T> type of predicate
     * @return predicate
     */
    public static <T> Predicate<T> never() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
