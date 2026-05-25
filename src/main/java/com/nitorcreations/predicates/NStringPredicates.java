package com.nitorcreations.predicates;

import java.util.Objects;
import java.util.function.Predicate;
import static com.nitorcreations.predicates.NPredicates.not;
import static com.nitorcreations.predicates.NPredicates.notNull;
import static com.nitorcreations.streams.NStreams.asStream;
import static java.util.Arrays.asList;

public final class NStringPredicates {

    private NStringPredicates() {
        /**
         * prevent instantiation
         */
    }

    /**
     * Null-safely check that the string starts with the prefix. The predicate returns {@code false} if
     * target is {@code null}.
     *
     * @param prefix the prefix to match
     * @return predicate
     */
    public static Predicate<String> startsWith(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Null-safely check that the string ends with the suffix. The predicate returns {@code false} if
     * target is {@code null}.
     *
     * @param suffix the suffix to match
     * @return predicate
     */
    public static Predicate<String> endsWith(String suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string is either empty or contains only whitespace. The predicate returns {@code true} if
     * target is {@code null}.
     *
     * @return predicate
     */
    public static Predicate<String> isBlank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string is either empty or contains only whitespace. The predicate returns {@code false} if
     * target is {@code null}.
     *
     * @return predicate
     */
    public static Predicate<String> notBlank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string contains the substring
     *
     * @param substring the string to find
     * @return predicate
     */
    public static Predicate<String> contains(String substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string contains all of the substrings in any order
     *
     * @param substring the strings to find
     * @return predicate
     */
    public static Predicate<String> containsAll(String... substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string contains all of the substrings in any order
     *
     * @return predicate
     * @param substrings
     */
    public static Predicate<String> containsAll(Iterable<String> substrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string contains any of the substrings
     *
     * @param substring the strings to find
     * @return predicate
     */
    public static Predicate<String> containsAny(String... substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string contains any of the substrings
     *
     * @return predicate
     * @param substrings
     */
    public static Predicate<String> containsAny(Iterable<String> substrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string does not contain the substring. The predicate will return {@code false}
     * is target is {@code null}
     *
     * @param substring the string to find
     * @return predicate
     */
    public static Predicate<String> doesNotContain(String substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string does not contain any of the the substrings. The predicate will return {@code false}
     * is target is {@code null}
     *
     * @param substring the string to find
     * @return predicate
     */
    public static Predicate<String> doesNotContainAnyOf(String... substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string does not contain any of the the substrings. The predicate will return {@code false}
     * is target is {@code null}
     *
     * @return predicate
     * @param substrings
     */
    public static Predicate<String> doesNotContainAnyOf(Iterable<String> substrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string does not contain any of the the substrings. The predicate will return {@code false}
     * is target is {@code null}
     *
     * @param substring the string to find
     * @return predicate
     */
    public static Predicate<String> doesNotContainAllOf(String... substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check that the non-null string does not contain any of the the substrings. The predicate will return {@code false}
     * is target is {@code null}
     *
     * @return predicate
     * @param substrings
     */
    public static Predicate<String> doesNotContainAllOf(Iterable<String> substrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
