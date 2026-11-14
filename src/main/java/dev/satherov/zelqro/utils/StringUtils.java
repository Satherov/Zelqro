package dev.satherov.zelqro.utils;

import lombok.experimental.UtilityClass;

import com.google.errorprone.annotations.FormatMethod;
import com.google.errorprone.annotations.FormatString;

import org.intellij.lang.annotations.PrintFormat;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

///
/// Changes the case of strings, formats them and checks them for content.
///
@UtilityClass
public class StringUtils {
    
    ///
    /// Strips every given word of its leading and trailing whitespace and drops the blank ones.
    ///
    private static List<String> strip(String... words) {
        return Arrays.stream(words)
                .filter(word -> !word.isBlank())
                .map(String::strip)
                .toList();
    }
    
    ///
    /// Capitalizes every given word and then joins them with the given delimiter.
    ///
    private static String capitalizeAll(List<String> words, String delimiter) {
        return words.stream()
                .map(StringUtils::capitalize)
                .collect(Collectors.joining(delimiter));
    }
    
    ///
    /// Converts the given string to upper case using [Locale#ROOT].
    ///
    /// @param value The string to convert.
    ///
    /// @return The string in upper case.
    ///
    @Contract(pure = true)
    public static String upper(String value) {
        return value.toUpperCase(Locale.ROOT);
    }
    
    ///
    /// Converts the given string to lower case using [Locale#ROOT].
    ///
    /// @param value The string to convert.
    ///
    /// @return The string in lower case.
    ///
    @Contract(pure = true)
    public static String lower(String value) {
        return value.toLowerCase(Locale.ROOT);
    }
    
    ///
    /// Formats the given format string with the given arguments using [Locale#ROOT].
    ///
    /// @param format The format string.
    /// @param args   The arguments to format the string with.
    ///
    /// @return The formatted string.
    ///
    @FormatMethod
    public static String format(@PrintFormat @FormatString String format, @Nullable Object... args) {
        return String.format(Locale.ROOT, format, args);
    }
    
    ///
    /// Capitalizes the given string by converting its first code point to title case and
    /// the rest to lower case using [Locale#ROOT].
    ///
    /// If the string is empty, it will be returned as is.
    ///
    /// @param value The string to capitalize.
    ///
    /// @return The capitalized string.
    ///
    @Contract(pure = true)
    public static String capitalize(String value) {
        if (value.isEmpty()) {
            return value;
        }
        
        int first = value.codePointAt(0);
        return Character.toString(Character.toTitleCase(first)) + StringUtils.lower(value.substring(Character.charCount(first)));
    }
    
    ///
    /// @param value The string to check.
    ///
    /// @return `true` if the string is `null` or empty.
    ///
    /// @see #isNullOrBlank(String)
    ///
    @Contract(value = "null -> true", pure = true)
    public static boolean isNullOrEmpty(@Nullable String value) {
        return value == null || value.isEmpty();
    }
    
    ///
    /// @param value The string to check.
    ///
    /// @return `true` if the string is `null`, empty, or only whitespace.
    ///
    /// @see #isNullOrEmpty(String)
    ///
    @Contract(value = "null -> true", pure = true)
    public static boolean isNullOrBlank(@Nullable String value) {
        return value == null || value.isBlank();
    }
    
    ///
    /// Converts the given sentence to one camel-case string.
    ///
    /// Words are separated by any whitespace.
    ///
    /// ```
    /// StringUtils.toCamelCase("This is a sentence") -> "thisIsASentence"
    /// ```
    ///
    /// @param sentence The sentence to convert.
    ///
    /// @return The camel-case string, or an empty string if the sentence is blank.
    ///
    /// @see #toCamelCase(String...)
    ///
    @Contract(pure = true)
    public static String toCamelCase(String sentence) {
        return StringUtils.toCamelCase(SplittingUtils.onWhitespace(sentence));
    }
    
    ///
    /// Converts the given words to one camel-case string.
    ///
    /// Every word is stripped of its leading and trailing whitespace, and blank words are left out.
    /// Whitespace inside a word stays as it is.
    ///
    /// ```
    /// StringUtils.toCamelCase("This", "is", "a", "sentence") -> "thisIsASentence"
    /// ```
    ///
    /// @param words The words to convert.
    ///
    /// @return The camel-case string, or an empty string if all words are blank.
    ///
    /// @see #toCamelCase(String)
    ///
    @Contract(pure = true)
    public static String toCamelCase(String... words) {
        List<String> stripped = StringUtils.strip(words);
        if (stripped.isEmpty()) {
            return "";
        }
        
        return StringUtils.lower(stripped.getFirst()) + StringUtils.capitalizeAll(stripped.subList(1, stripped.size()), "");
    }
    
    ///
    /// Converts the given sentence to one pascal-case string.
    ///
    /// Words are separated by any whitespace.
    ///
    /// ```
    /// StringUtils.toPascalCase("This is a sentence") -> "ThisIsASentence"
    /// ```
    ///
    /// @param sentence The sentence to convert.
    ///
    /// @return The pascal-case string, or an empty string if the sentence is blank.
    ///
    /// @see #toPascalCase(String...)
    ///
    @Contract(pure = true)
    public static String toPascalCase(String sentence) {
        return StringUtils.toPascalCase(SplittingUtils.onWhitespace(sentence));
    }
    
    ///
    /// Converts the given words to one pascal-case string.
    ///
    /// Every word is stripped of its leading and trailing whitespace, and blank words are left out.
    /// Whitespace inside a word stays as it is.
    ///
    /// ```
    /// StringUtils.toPascalCase("This", "is", "a", "sentence") -> "ThisIsASentence"
    /// ```
    ///
    /// @param words The words to convert.
    ///
    /// @return The pascal-case string, or an empty string if all words are blank.
    ///
    /// @see #toPascalCase(String)
    ///
    @Contract(pure = true)
    public static String toPascalCase(String... words) {
        return StringUtils.capitalizeAll(StringUtils.strip(words), "");
    }
    
    ///
    /// Converts the given sentence to one snake-case string.
    ///
    /// Words are separated by any whitespace.
    ///
    /// ```
    /// StringUtils.toSnakeCase("This is a sentence") -> "this_is_a_sentence"
    /// ```
    ///
    /// @param sentence The sentence to convert.
    ///
    /// @return The snake-case string, or an empty string if the sentence is blank.
    ///
    /// @see #toSnakeCase(String...)
    ///
    @Contract(pure = true)
    public static String toSnakeCase(String sentence) {
        return StringUtils.toSnakeCase(SplittingUtils.onWhitespace(sentence));
    }
    
    ///
    /// Converts the given words to one snake-case string.
    ///
    /// Every word is stripped of its leading and trailing whitespace, and blank words are left out.
    /// Whitespace inside a word stays as it is.
    ///
    /// ```
    /// StringUtils.toSnakeCase("This", "is", "a", "sentence") -> "this_is_a_sentence"
    /// ```
    ///
    /// @param words The words to convert.
    ///
    /// @return The snake-case string, or an empty string if all words are blank.
    ///
    /// @see #toSnakeCase(String)
    ///
    @Contract(pure = true)
    public static String toSnakeCase(String... words) {
        return StringUtils.lower(String.join("_", StringUtils.strip(words)));
    }
    
    ///
    /// Converts the given sentence to one kebab-case string.
    ///
    /// Words are separated by any whitespace.
    ///
    /// ```
    /// StringUtils.toKebabCase("This is a sentence") -> "this-is-a-sentence"
    /// ```
    ///
    /// @param sentence The sentence to convert.
    ///
    /// @return The kebab-case string, or an empty string if the sentence is blank.
    ///
    /// @see #toKebabCase(String...)
    ///
    @Contract(pure = true)
    public static String toKebabCase(String sentence) {
        return StringUtils.toKebabCase(SplittingUtils.onWhitespace(sentence));
    }
    
    ///
    /// Converts the given words to one kebab-case string.
    ///
    /// Every word is stripped of its leading and trailing whitespace, and blank words are left out.
    /// Whitespace inside a word stays as it is.
    ///
    /// ```
    /// StringUtils.toKebabCase("This", "is", "a", "sentence") -> "this-is-a-sentence"
    /// ```
    ///
    /// @param words The words to convert.
    ///
    /// @return The kebab-case string, or an empty string if all words are blank.
    ///
    /// @see #toKebabCase(String)
    ///
    @Contract(pure = true)
    public static String toKebabCase(String... words) {
        return StringUtils.lower(String.join("-", StringUtils.strip(words)));
    }
    
    ///
    /// Converts the given sentence to one train-case string.
    ///
    /// Words are separated by any whitespace.
    ///
    /// ```
    /// StringUtils.toTrainCase("This is a sentence") -> "This-Is-A-Sentence"
    /// ```
    ///
    /// @param sentence The sentence to convert.
    ///
    /// @return The train-case string, or an empty string if the sentence is blank.
    ///
    /// @see #toTrainCase(String...)
    ///
    @Contract(pure = true)
    public static String toTrainCase(String sentence) {
        return StringUtils.toTrainCase(SplittingUtils.onWhitespace(sentence));
    }
    
    ///
    /// Converts the given words to one train-case string.
    ///
    /// Every word is stripped of its leading and trailing whitespace, and blank words are left out.
    /// Whitespace inside a word stays as it is.
    ///
    /// ```
    /// StringUtils.toTrainCase("This", "is", "a", "sentence") -> "This-Is-A-Sentence"
    /// ```
    ///
    /// @param words The words to convert.
    ///
    /// @return The train-case string, or an empty string if all words are blank.
    ///
    /// @see #toTrainCase(String)
    ///
    @Contract(pure = true)
    public static String toTrainCase(String... words) {
        return StringUtils.capitalizeAll(StringUtils.strip(words), "-");
    }
    
    ///
    /// Converts the given sentence to one title-case string.
    ///
    /// Words are separated by any whitespace.
    ///
    /// ```
    /// StringUtils.toTitleCase("This is a sentence") -> "This Is A Sentence"
    /// ```
    ///
    /// @param sentence The sentence to convert.
    ///
    /// @return The title-case string, or an empty string if the sentence is blank.
    ///
    /// @see #toTitleCase(String...)
    ///
    @Contract(pure = true)
    public static String toTitleCase(String sentence) {
        return StringUtils.toTitleCase(SplittingUtils.onWhitespace(sentence));
    }
    
    ///
    /// Converts the given words to one title-case string.
    ///
    /// Every word is stripped of its leading and trailing whitespace, and blank words are left out.
    /// Whitespace inside a word stays as it is.
    ///
    /// ```
    /// StringUtils.toTitleCase("This", "is", "a", "sentence") -> "This Is A Sentence"
    /// ```
    ///
    /// @param words The words to convert.
    ///
    /// @return The title-case string, or an empty string if all words are blank.
    ///
    /// @see #toTitleCase(String)
    ///
    @Contract(pure = true)
    public static String toTitleCase(String... words) {
        return StringUtils.capitalizeAll(StringUtils.strip(words), " ");
    }
    
    ///
    /// Converts the given sentence to one sentence-case string.
    ///
    /// Words are separated by any whitespace.
    ///
    /// ```
    /// StringUtils.toSentenceCase("This is a sentence") -> "This is a sentence"
    /// ```
    ///
    /// @param sentence The sentence to convert.
    ///
    /// @return The sentence-case string, or an empty string if the sentence is blank.
    ///
    /// @see #toSentenceCase(String...)
    ///
    @Contract(pure = true)
    public static String toSentenceCase(String sentence) {
        return StringUtils.toSentenceCase(SplittingUtils.onWhitespace(sentence));
    }
    
    ///
    /// Converts the given words to one sentence-case string.
    ///
    /// Every word is stripped of its leading and trailing whitespace, and blank words are left out.
    /// Whitespace inside a word stays as it is.
    ///
    /// ```
    /// StringUtils.toSentenceCase("This", "is", "a", "sentence") -> "This is a sentence"
    /// ```
    ///
    /// @param words The words to convert.
    ///
    /// @return The sentence-case string, or an empty string if all words are blank.
    ///
    /// @see #toSentenceCase(String)
    ///
    @Contract(pure = true)
    public static String toSentenceCase(String... words) {
        return StringUtils.capitalize(String.join(" ", StringUtils.strip(words)));
    }
}
