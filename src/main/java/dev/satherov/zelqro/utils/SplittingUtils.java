package dev.satherov.zelqro.utils;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.predicate.CharBiPredicate;
import dev.satherov.zelqro.predicate.CharPredicate;
import dev.satherov.zelqro.predicate.IntPredicate;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Range;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntUnaryOperator;
import java.util.regex.Pattern;

///
/// Utility for splitting strings on delimiters and at boundaries between neighboring characters.
///
/// A split on delimiters drops the delimiters and every empty segment between them.
/// The `onKeepEmpty` methods keep the empty segments.
/// A split at boundaries keeps every character.
///
@UtilityClass
public class SplittingUtils {
    
    ///
    /// The empty array of segments that an empty string splits into.
    ///
    private static final String[] EMPTY = new String[0];
    
    ///
    /// The pattern of a run of code points that are neither letters nor digits.
    ///
    private static final Pattern SEPARATOR = Pattern.compile("[^\\p{javaLetterOrDigit}]+");
    
    ///
    /// Splits the given code points before every index that the given boundary test matches.
    ///
    private static String[] atCodePointBoundary(int[] codePoints, IntPredicate boundary) {
        if (codePoints.length == 0) {
            return SplittingUtils.EMPTY;
        }
        
        List<String> parts = new ArrayList<>();
        int start = 0;
        for (int i = 1; i < codePoints.length; i++) {
            if (!boundary.test(i)) {
                continue;
            }
            
            parts.add(new String(codePoints, start, i - start));
            start = i;
        }
        
        parts.add(new String(codePoints, start, codePoints.length - start));
        return parts.toArray(String[]::new);
    }
    
    ///
    /// If a case boundary falls before the code point at the given index.
    ///
    @Contract(pure = true)
    private static boolean isCaseBoundary(int[] codePoints, int index) {
        int previous = codePoints[index - 1];
        int current = codePoints[index];
        boolean hump = Character.isLowerCase(previous) && Character.isUpperCase(current);
        boolean acronym = Character.isUpperCase(previous) && Character.isUpperCase(current) && index + 1 < codePoints.length && Character.isLowerCase(codePoints[index + 1]);
        return hump || acronym;
    }
    
    ///
    /// If a digit boundary falls before the code point at the given index.
    ///
    @Contract(pure = true)
    private static boolean isDigitBoundary(int[] codePoints, int index) {
        return Character.isDigit(codePoints[index - 1]) != Character.isDigit(codePoints[index]);
    }
    
    ///
    /// If a digit or case boundary falls before the code point at the given index of a run of letters and digits.
    ///
    @Contract(pure = true)
    private static boolean isWordBoundary(int[] codePoints, int index) {
        return SplittingUtils.isDigitBoundary(codePoints, index) || SplittingUtils.isCaseBoundary(codePoints, index);
    }
    
    ///
    /// Throws an [IllegalArgumentException] if the given delimiter is empty.
    ///
    private static void checkDelimiter(String delimiter) {
        if (delimiter.isEmpty()) {
            throw new IllegalArgumentException("Delimiter is empty");
        }
    }
    
    ///
    /// Throws an [IllegalArgumentException] if the given limit is below one.
    ///
    private static void checkLimit(int limit) {
        if (limit < 1) {
            throw new IllegalArgumentException("Limit '" + limit + "' is below one");
        }
    }
    
    ///
    /// The index of the first character from the given index on that matches the given predicate, or `-1` if none does.
    ///
    private static int indexOf(String value, CharPredicate delimiter, int from) {
        for (int i = from; i < value.length(); i++) {
            if (delimiter.test(value.charAt(i))) {
                return i;
            }
        }
        
        return -1;
    }
    
    ///
    /// Splits the given string into at most `limit` segments and drops the empty ones.
    ///
    /// The operator maps an index to the start of the next delimiter from there on, or to `-1` if there is none.
    ///
    private static String[] dropEmpty(String value, int length, int limit, IntUnaryOperator next) {
        List<String> parts = new ArrayList<>();
        int start = 0;
        for (int match = next.applyAsInt(0); match >= 0; match = next.applyAsInt(start)) {
            if (match > start) {
                if (parts.size() == limit - 1) {
                    break;
                }
                
                parts.add(value.substring(start, match));
            }
            
            start = match + length;
        }
        
        if (start < value.length()) {
            parts.add(value.substring(start));
        }
        
        return parts.toArray(String[]::new);
    }
    
    ///
    /// Splits the given string into at most `limit` segments and keeps the empty ones.
    ///
    /// The operator maps an index to the start of the next delimiter from there on, or to `-1` if there is none.
    ///
    private static String[] keepEmpty(String value, int length, int limit, IntUnaryOperator next) {
        List<String> parts = new ArrayList<>();
        int start = 0;
        for (int match = next.applyAsInt(0); match >= 0 && parts.size() < limit - 1; match = next.applyAsInt(start)) {
            parts.add(value.substring(start, match));
            start = match + length;
        }
        
        parts.add(value.substring(start));
        return parts.toArray(String[]::new);
    }
    
    ///
    /// Splits the given string on every occurrence of the given delimiter.
    ///
    /// ```
    /// SplittingUtils.on("a,b,,c", ',') -> ["a", "b", "c"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The character to split on.
    ///
    /// @return The segments between the delimiters.
    ///
    /// @see #on(String, String)
    /// @see #on(String, CharPredicate)
    /// @see #on(String, char, int)
    /// @see #on(String, String, int)
    /// @see #on(String, CharPredicate, int)
    /// @see #onAny(String, char[])
    /// @see #onKeepEmpty(String, char)
    ///
    @Contract(pure = true)
    public static String[] on(String value, char delimiter) {
        return SplittingUtils.on(value, delimiter, Integer.MAX_VALUE);
    }
    
    ///
    /// Splits the given string on every occurrence of the given delimiter.
    ///
    /// The delimiter is matched as plain text.
    ///
    /// ```
    /// SplittingUtils.on("a::b::c", "::") -> ["a", "b", "c"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The sequence to split on.
    ///
    /// @return The segments between the delimiters.
    ///
    /// @throws IllegalArgumentException If the delimiter is empty.
    ///
    /// @see #on(String, char)
    /// @see #on(String, CharPredicate)
    /// @see #on(String, char, int)
    /// @see #on(String, String, int)
    /// @see #on(String, CharPredicate, int)
    /// @see #onAny(String, char[])
    /// @see #onKeepEmpty(String, String)
    ///
    @Contract(pure = true)
    public static String[] on(String value, String delimiter) {
        return SplittingUtils.on(value, delimiter, Integer.MAX_VALUE);
    }
    
    ///
    /// Splits the given string on every character that matches the given predicate.
    ///
    /// ```
    /// SplittingUtils.on("a1b22c", Character::isDigit) -> ["a", "b", "c"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The predicate that decides which characters split the string.
    ///
    /// @return The segments between the delimiters.
    ///
    /// @see #on(String, char)
    /// @see #on(String, String)
    /// @see #on(String, char, int)
    /// @see #on(String, String, int)
    /// @see #on(String, CharPredicate, int)
    /// @see #onAny(String, char[])
    /// @see #onKeepEmpty(String, CharPredicate)
    ///
    public static String[] on(String value, CharPredicate delimiter) {
        return SplittingUtils.on(value, delimiter, Integer.MAX_VALUE);
    }
    
    ///
    /// Splits the given string on every occurrence of the given delimiter, into at most `limit` segments.
    ///
    /// The last segment holds the rest of the string, starting after any delimiters directly before it.
    /// Empty segments do not count towards the limit.
    ///
    /// ```
    /// SplittingUtils.on("k=a=b", '=', 2) -> ["k", "a=b"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The character to split on.
    /// @param limit     The maximum number of segments.
    ///
    /// @return The segments between the delimiters.
    ///
    /// @throws IllegalArgumentException If the limit is below one.
    ///
    /// @see #on(String, char)
    /// @see #on(String, String)
    /// @see #on(String, CharPredicate)
    /// @see #on(String, String, int)
    /// @see #on(String, CharPredicate, int)
    /// @see #onAny(String, char[])
    /// @see #onKeepEmpty(String, char, int)
    ///
    @Contract(pure = true)
    public static String[] on(String value, char delimiter, @Range(from = 1, to = Integer.MAX_VALUE) int limit) {
        return SplittingUtils.on(value, character -> character == delimiter, limit);
    }
    
    ///
    /// Splits the given string on every occurrence of the given delimiter, into at most `limit` segments.
    ///
    /// The delimiter is matched as plain text.
    ///
    /// The last segment holds the rest of the string, starting after any delimiters directly before it.
    /// Empty segments do not count towards the limit.
    ///
    /// ```
    /// SplittingUtils.on("a::b::c", "::", 2) -> ["a", "b::c"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The sequence to split on.
    /// @param limit     The maximum number of segments.
    ///
    /// @return The segments between the delimiters.
    ///
    /// @throws IllegalArgumentException If the delimiter is empty or the limit is below one.
    ///
    /// @see #on(String, char)
    /// @see #on(String, String)
    /// @see #on(String, CharPredicate)
    /// @see #on(String, char, int)
    /// @see #on(String, CharPredicate, int)
    /// @see #onAny(String, char[])
    /// @see #onKeepEmpty(String, String, int)
    ///
    @Contract(pure = true)
    public static String[] on(String value, String delimiter, @Range(from = 1, to = Integer.MAX_VALUE) int limit) {
        SplittingUtils.checkDelimiter(delimiter);
        SplittingUtils.checkLimit(limit);
        return SplittingUtils.dropEmpty(value, delimiter.length(), limit, from -> value.indexOf(delimiter, from));
    }
    
    ///
    /// Splits the given string on every character that matches the given predicate, into at most `limit` segments.
    ///
    /// The last segment holds the rest of the string, starting after any delimiters directly before it.
    /// Empty segments do not count towards the limit.
    ///
    /// ```
    /// SplittingUtils.on("a1b22c", Character::isDigit, 2) -> ["a", "b22c"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The predicate that decides which characters split the string.
    /// @param limit     The maximum number of segments.
    ///
    /// @return The segments between the delimiters.
    ///
    /// @throws IllegalArgumentException If the limit is below one.
    ///
    /// @see #on(String, char)
    /// @see #on(String, String)
    /// @see #on(String, CharPredicate)
    /// @see #on(String, char, int)
    /// @see #on(String, String, int)
    /// @see #onAny(String, char[])
    /// @see #onKeepEmpty(String, CharPredicate, int)
    ///
    public static String[] on(String value, CharPredicate delimiter, @Range(from = 1, to = Integer.MAX_VALUE) int limit) {
        SplittingUtils.checkLimit(limit);
        return SplittingUtils.dropEmpty(value, 1, limit, from -> SplittingUtils.indexOf(value, delimiter, from));
    }
    
    ///
    /// Splits the given string on every occurrence of any of the given delimiters.
    ///
    /// ```
    /// SplittingUtils.onAny("a,b;c d", ',', ';', ' ') -> ["a", "b", "c", "d"]
    /// ```
    ///
    /// @param value      The string to split.
    /// @param delimiters The characters to split on.
    ///
    /// @return The segments between the delimiters.
    ///
    /// @see #on(String, char)
    /// @see #on(String, String)
    /// @see #on(String, CharPredicate)
    /// @see #on(String, char, int)
    /// @see #on(String, String, int)
    /// @see #on(String, CharPredicate, int)
    ///
    @Contract(pure = true)
    public static String[] onAny(String value, char... delimiters) {
        String set = String.valueOf(delimiters);
        return SplittingUtils.on(value, character -> set.indexOf(character) >= 0);
    }
    
    ///
    /// Splits the given string on every occurrence of the given delimiter.
    ///
    /// Every empty segment is kept, at the start and the end of the string as well.
    ///
    /// ```
    /// SplittingUtils.onKeepEmpty("a,,c,", ',') -> ["a", "", "c", ""]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The character to split on.
    ///
    /// @return The segments between the delimiters, or one empty string if the string is empty.
    ///
    /// @see #onKeepEmpty(String, String)
    /// @see #onKeepEmpty(String, CharPredicate)
    /// @see #onKeepEmpty(String, char, int)
    /// @see #onKeepEmpty(String, String, int)
    /// @see #onKeepEmpty(String, CharPredicate, int)
    /// @see #on(String, char)
    ///
    @Contract(pure = true)
    public static String[] onKeepEmpty(String value, char delimiter) {
        return SplittingUtils.onKeepEmpty(value, delimiter, Integer.MAX_VALUE);
    }
    
    ///
    /// Splits the given string on every occurrence of the given delimiter.
    ///
    /// The delimiter is matched as plain text.
    ///
    /// Every empty segment is kept, at the start and the end of the string as well.
    ///
    /// ```
    /// SplittingUtils.onKeepEmpty("a::::c", "::") -> ["a", "", "c"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The sequence to split on.
    ///
    /// @return The segments between the delimiters, or one empty string if the string is empty.
    ///
    /// @throws IllegalArgumentException If the delimiter is empty.
    ///
    /// @see #onKeepEmpty(String, char)
    /// @see #onKeepEmpty(String, CharPredicate)
    /// @see #onKeepEmpty(String, char, int)
    /// @see #onKeepEmpty(String, String, int)
    /// @see #onKeepEmpty(String, CharPredicate, int)
    /// @see #on(String, String)
    ///
    @Contract(pure = true)
    public static String[] onKeepEmpty(String value, String delimiter) {
        return SplittingUtils.onKeepEmpty(value, delimiter, Integer.MAX_VALUE);
    }
    
    ///
    /// Splits the given string on every character that matches the given predicate.
    ///
    /// Every empty segment is kept, at the start and the end of the string as well.
    ///
    /// ```
    /// SplittingUtils.onKeepEmpty("a1b22c", Character::isDigit) -> ["a", "b", "", "c"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The predicate that decides which characters split the string.
    ///
    /// @return The segments between the delimiters, or one empty string if the string is empty.
    ///
    /// @see #onKeepEmpty(String, char)
    /// @see #onKeepEmpty(String, String)
    /// @see #onKeepEmpty(String, char, int)
    /// @see #onKeepEmpty(String, String, int)
    /// @see #onKeepEmpty(String, CharPredicate, int)
    /// @see #on(String, CharPredicate)
    ///
    public static String[] onKeepEmpty(String value, CharPredicate delimiter) {
        return SplittingUtils.onKeepEmpty(value, delimiter, Integer.MAX_VALUE);
    }
    
    ///
    /// Splits the given string on every occurrence of the given delimiter, into at most `limit` segments.
    ///
    /// Every empty segment is kept, at the start and the end of the string as well.
    /// The last segment holds the rest of the string.
    ///
    /// ```
    /// SplittingUtils.onKeepEmpty("k==b", '=', 2) -> ["k", "=b"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The character to split on.
    /// @param limit     The maximum number of segments.
    ///
    /// @return The segments between the delimiters, or one empty string if the string is empty.
    ///
    /// @throws IllegalArgumentException If the limit is below one.
    ///
    /// @see #onKeepEmpty(String, char)
    /// @see #onKeepEmpty(String, String)
    /// @see #onKeepEmpty(String, CharPredicate)
    /// @see #onKeepEmpty(String, String, int)
    /// @see #onKeepEmpty(String, CharPredicate, int)
    /// @see #on(String, char, int)
    ///
    @Contract(pure = true)
    public static String[] onKeepEmpty(String value, char delimiter, @Range(from = 1, to = Integer.MAX_VALUE) int limit) {
        return SplittingUtils.onKeepEmpty(value, character -> character == delimiter, limit);
    }
    
    ///
    /// Splits the given string on every occurrence of the given delimiter, into at most `limit` segments.
    ///
    /// The delimiter is matched as plain text.
    ///
    /// Every empty segment is kept, at the start and the end of the string as well.
    /// The last segment holds the rest of the string.
    ///
    /// ```
    /// SplittingUtils.onKeepEmpty("k::::b", "::", 2) -> ["k", "::b"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The sequence to split on.
    /// @param limit     The maximum number of segments.
    ///
    /// @return The segments between the delimiters, or one empty string if the string is empty.
    ///
    /// @throws IllegalArgumentException If the delimiter is empty or the limit is below one.
    ///
    /// @see #onKeepEmpty(String, char)
    /// @see #onKeepEmpty(String, String)
    /// @see #onKeepEmpty(String, CharPredicate)
    /// @see #onKeepEmpty(String, char, int)
    /// @see #onKeepEmpty(String, CharPredicate, int)
    /// @see #on(String, String, int)
    ///
    @Contract(pure = true)
    public static String[] onKeepEmpty(String value, String delimiter, @Range(from = 1, to = Integer.MAX_VALUE) int limit) {
        SplittingUtils.checkDelimiter(delimiter);
        SplittingUtils.checkLimit(limit);
        return SplittingUtils.keepEmpty(value, delimiter.length(), limit, from -> value.indexOf(delimiter, from));
    }
    
    ///
    /// Splits the given string on every character that matches the given predicate, into at most `limit` segments.
    ///
    /// Every empty segment is kept, at the start and the end of the string as well.
    /// The last segment holds the rest of the string.
    ///
    /// ```
    /// SplittingUtils.onKeepEmpty("a11b", Character::isDigit, 2) -> ["a", "1b"]
    /// ```
    ///
    /// @param value     The string to split.
    /// @param delimiter The predicate that decides which characters split the string.
    /// @param limit     The maximum number of segments.
    ///
    /// @return The segments between the delimiters, or one empty string if the string is empty.
    ///
    /// @throws IllegalArgumentException If the limit is below one.
    ///
    /// @see #onKeepEmpty(String, char)
    /// @see #onKeepEmpty(String, String)
    /// @see #onKeepEmpty(String, CharPredicate)
    /// @see #onKeepEmpty(String, char, int)
    /// @see #onKeepEmpty(String, String, int)
    /// @see #on(String, CharPredicate, int)
    ///
    public static String[] onKeepEmpty(String value, CharPredicate delimiter, @Range(from = 1, to = Integer.MAX_VALUE) int limit) {
        SplittingUtils.checkLimit(limit);
        return SplittingUtils.keepEmpty(value, 1, limit, from -> SplittingUtils.indexOf(value, delimiter, from));
    }
    
    ///
    /// Splits the given string on every run of whitespace.
    ///
    /// ```
    /// SplittingUtils.onWhitespace("  this is\ta sentence ") -> ["this", "is", "a", "sentence"]
    /// ```
    ///
    /// @param value The string to split.
    ///
    /// @return The words of the string.
    ///
    @Contract(pure = true)
    public static String[] onWhitespace(String value) {
        return SplittingUtils.on(value, Character::isWhitespace);
    }
    
    ///
    /// Splits the given string into its lines.
    ///
    /// A line ends at `\n`, `\r`, or `\r\n`.
    /// Empty lines are kept, but a trailing terminator gives no final empty line, as with [String#lines()].
    ///
    /// ```
    /// SplittingUtils.onLines("a\n\nb\n") -> ["a", "", "b"]
    /// ```
    ///
    /// @param value The string to split.
    ///
    /// @return The lines of the string.
    ///
    @Contract(pure = true)
    public static String[] onLines(String value) {
        return value.lines().toArray(String[]::new);
    }
    
    ///
    /// Splits the given string into chunks of the given length.
    ///
    /// The last chunk holds what is left over and may be shorter.
    ///
    /// The length is counted in code points, so the two halves of a surrogate pair always stay in one chunk.
    ///
    /// ```
    /// SplittingUtils.onLength("abcdefg", 3) -> ["abc", "def", "g"]
    /// ```
    ///
    /// @param value  The string to split.
    /// @param length The number of code points in every chunk but the last.
    ///
    /// @return The chunks of the string.
    ///
    /// @throws IllegalArgumentException If the length is below one.
    ///
    @Contract(pure = true)
    public static String[] onLength(String value, @Range(from = 1, to = Integer.MAX_VALUE) int length) {
        if (length < 1) {
            throw new IllegalArgumentException("Length '" + length + "' is below one");
        }
        
        int[] codePoints = value.codePoints().toArray();
        String[] chunks = new String[Math.ceilDiv(codePoints.length, length)];
        for (int i = 0; i < chunks.length; i++) {
            int start = i * length;
            chunks[i] = new String(codePoints, start, Math.min(length, codePoints.length - start));
        }
        
        return chunks;
    }
    
    ///
    /// Splits the given string between every two neighboring characters that the given predicate matches.
    ///
    /// The two halves of a surrogate pair always stay in one segment.
    ///
    /// ```
    /// SplittingUtils.atBoundary("aabba", (previous, current) -> previous != current) -> ["aa", "bb", "a"]
    /// ```
    ///
    /// @param value    The string to split.
    /// @param boundary The predicate that decides if two neighboring characters belong to different segments.
    ///
    /// @return The segments of the string.
    ///
    /// @see #atCaseBoundary(String)
    /// @see #atDigitBoundary(String)
    ///
    public static String[] atBoundary(String value, CharBiPredicate boundary) {
        if (value.isEmpty()) {
            return SplittingUtils.EMPTY;
        }
        
        List<String> parts = new ArrayList<>();
        int start = 0;
        for (int i = 1; i < value.length(); i++) {
            char previous = value.charAt(i - 1);
            char current = value.charAt(i);
            if (Character.isSurrogatePair(previous, current) || !boundary.test(previous, current)) {
                continue;
            }
            
            parts.add(value.substring(start, i));
            start = i;
        }
        
        parts.add(value.substring(start));
        return parts.toArray(String[]::new);
    }
    
    ///
    /// Splits the given string at every boundary between a lowercase and an uppercase character.
    ///
    /// A run of uppercase characters stays in one segment.
    /// If a lowercase character follows the run, the last character of the run will start the next segment.
    ///
    /// Characters are tested as code points.
    ///
    /// ```
    /// SplittingUtils.atCaseBoundary("helloWorld") -> ["hello", "World"]
    /// SplittingUtils.atCaseBoundary("HTTPServer") -> ["HTTP", "Server"]
    /// ```
    ///
    /// @param value The string to split.
    ///
    /// @return The segments of the string.
    ///
    /// @see #atBoundary(String, CharBiPredicate)
    /// @see #atDigitBoundary(String)
    ///
    @Contract(pure = true)
    public static String[] atCaseBoundary(String value) {
        int[] codePoints = value.codePoints().toArray();
        return SplittingUtils.atCodePointBoundary(codePoints, index -> SplittingUtils.isCaseBoundary(codePoints, index));
    }
    
    ///
    /// Splits the given string at every boundary between a digit and a code point that is not one.
    ///
    /// ```
    /// SplittingUtils.atDigitBoundary("abc123def") -> ["abc", "123", "def"]
    /// ```
    ///
    /// @param value The string to split.
    ///
    /// @return The segments of the string.
    ///
    /// @see #atBoundary(String, CharBiPredicate)
    /// @see #atCaseBoundary(String)
    ///
    @Contract(pure = true)
    public static String[] atDigitBoundary(String value) {
        int[] codePoints = value.codePoints().toArray();
        return SplittingUtils.atCodePointBoundary(codePoints, index -> SplittingUtils.isDigitBoundary(codePoints, index));
    }
    
    ///
    /// Splits the given string into its words.
    ///
    /// Anything other than a letter or a digit separates two words and is dropped.
    /// Every case boundary and every digit boundary separates two words as well.
    ///
    /// Characters are tested as code points.
    ///
    /// ```
    /// SplittingUtils.intoWords("parseHTTPResponse_v2") -> ["parse", "HTTP", "Response", "v", "2"]
    /// ```
    ///
    /// @param value The string to split.
    ///
    /// @return The words of the string.
    ///
    /// @see StringUtils
    ///
    @Contract(pure = true)
    public static String[] intoWords(String value) {
        return SplittingUtils.SEPARATOR.splitAsStream(value)
                .filter(part -> !part.isEmpty())
                .map(part -> part.codePoints().toArray())
                .flatMap(codePoints -> Arrays.stream(SplittingUtils.atCodePointBoundary(codePoints, index -> SplittingUtils.isWordBoundary(codePoints, index))))
                .toArray(String[]::new);
    }
}
