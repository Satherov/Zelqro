package dev.satherov.zelqro.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

///
/// Checks the delimiter, line, chunk, and boundary splits of [SplittingUtils].
///
public class SplittingUtilsTest {
    
    private static final String GRINNING_FACE = "😀";
    private static final String DESERET_CAPITAL_LONG_I = "𐐀";
    private static final String DESERET_SMALL_LONG_I = "𐐨";
    private static final String MATHEMATICAL_BOLD_ONE = "𝟏";
    
    @Test
    public void onCharDropsEmptySegments() {
        Assertions.assertArrayEquals(new String[]{ "a", "b", "c" }, SplittingUtils.on("a,b,,c", ','));
    }
    
    @Test
    public void onStringMatchesTheWholeDelimiter() {
        Assertions.assertArrayEquals(new String[]{ "a", "b", "c" }, SplittingUtils.on("a::b::c", "::"));
    }
    
    @Test
    public void onStringThrowsOnEmptyDelimiter() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.on("abc", ""));
    }
    
    @Test
    public void onPredicateSplitsOnEveryMatch() {
        Assertions.assertArrayEquals(new String[]{ "a", "b", "c" }, SplittingUtils.on("a1b22c", Character::isDigit));
    }
    
    @Test
    public void onWithLimitKeepsRestUnsplit() {
        Assertions.assertArrayEquals(new String[]{ "k", "a=b" }, SplittingUtils.on("k=a=b", '=', 2));
        Assertions.assertArrayEquals(new String[]{ "a", "b::c" }, SplittingUtils.on("a::b::c", "::", 2));
        Assertions.assertArrayEquals(new String[]{ "a", "b22c" }, SplittingUtils.on("a1b22c", Character::isDigit, 2));
    }
    
    @Test
    public void onWithLimitDoesNotCountEmptySegments() {
        Assertions.assertArrayEquals(new String[]{ "a", "b,,c," }, SplittingUtils.on(",,a,,b,,c,", ',', 2));
        Assertions.assertArrayEquals(new String[]{ "a", "b::::c" }, SplittingUtils.on("::a::::b::::c", "::", 2));
    }
    
    @Test
    public void onWithLimitGivesNoEmptyRest() {
        Assertions.assertArrayEquals(new String[]{ "a" }, SplittingUtils.on("a,,", ',', 2));
        Assertions.assertArrayEquals(new String[0], SplittingUtils.on(",,", ',', 1));
        Assertions.assertArrayEquals(new String[0], SplittingUtils.on("", ',', 1));
    }
    
    @Test
    public void onWithLimitOfOneOnlySkipsLeadingDelimiters() {
        Assertions.assertArrayEquals(new String[]{ "a,b," }, SplittingUtils.on(",a,b,", ',', 1));
    }
    
    @Test
    public void onWithLimitAboveSegmentCountSplitsEverything() {
        Assertions.assertArrayEquals(new String[]{ "a", "b", "c" }, SplittingUtils.on("a,b,,c", ',', 4));
    }
    
    @Test
    public void onKeepEmptyKeepsEveryEmptySegment() {
        Assertions.assertArrayEquals(new String[]{ "a", "", "c", "" }, SplittingUtils.onKeepEmpty("a,,c,", ','));
        Assertions.assertArrayEquals(new String[]{ "", "a" }, SplittingUtils.onKeepEmpty(",a", ','));
        Assertions.assertArrayEquals(new String[]{ "k", "" }, SplittingUtils.onKeepEmpty("k=", '='));
        Assertions.assertArrayEquals(new String[]{ "a", "", "c" }, SplittingUtils.onKeepEmpty("a::::c", "::"));
        Assertions.assertArrayEquals(new String[]{ "a", "b", "", "c" }, SplittingUtils.onKeepEmpty("a1b22c", Character::isDigit));
    }
    
    @Test
    public void onKeepEmptyOfEmptyStringIsOneEmptySegment() {
        Assertions.assertArrayEquals(new String[]{ "" }, SplittingUtils.onKeepEmpty("", ','));
        Assertions.assertArrayEquals(new String[]{ "" }, SplittingUtils.onKeepEmpty("", "::"));
        Assertions.assertArrayEquals(new String[]{ "" }, SplittingUtils.onKeepEmpty("", Character::isDigit, 1));
    }
    
    @Test
    public void onKeepEmptyWithLimitKeepsRestUnsplit() {
        Assertions.assertArrayEquals(new String[]{ "k", "=b" }, SplittingUtils.onKeepEmpty("k==b", '=', 2));
        Assertions.assertArrayEquals(new String[]{ "k", "::b" }, SplittingUtils.onKeepEmpty("k::::b", "::", 2));
        Assertions.assertArrayEquals(new String[]{ "a", "1b" }, SplittingUtils.onKeepEmpty("a11b", Character::isDigit, 2));
    }
    
    @Test
    public void onKeepEmptyCountsEmptySegmentsTowardsLimit() {
        Assertions.assertArrayEquals(new String[]{ "", "", "a,b" }, SplittingUtils.onKeepEmpty(",,a,b", ',', 3));
        Assertions.assertArrayEquals(new String[]{ ",,a" }, SplittingUtils.onKeepEmpty(",,a", ',', 1));
    }
    
    @Test
    public void limitBelowOneThrows() {
        for (int limit : new int[]{ 0, -1 }) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.on("ab", ',', limit));
            Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.on("ab", "::", limit));
            Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.on("ab", Character::isDigit, limit));
            Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.onKeepEmpty("ab", ',', limit));
            Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.onKeepEmpty("ab", "::", limit));
            Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.onKeepEmpty("ab", Character::isDigit, limit));
        }
    }
    
    @Test
    public void emptyDelimiterThrowsInEveryForm() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.on("abc", "", 2));
        Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.onKeepEmpty("abc", ""));
        Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.onKeepEmpty("abc", "", 2));
    }
    
    @Test
    public void onAnySplitsOnEveryDelimiter() {
        Assertions.assertArrayEquals(new String[]{ "a", "b", "c", "d" }, SplittingUtils.onAny("a,b;c d", ',', ';', ' '));
    }
    
    @Test
    public void onWhitespaceSplitsOnEveryRun() {
        Assertions.assertArrayEquals(new String[]{ "this", "is", "a", "sentence" }, SplittingUtils.onWhitespace("  this is\ta sentence "));
    }
    
    @Test
    public void onLinesKeepsEmptyLines() {
        Assertions.assertArrayEquals(new String[]{ "a", "", "b" }, SplittingUtils.onLines("a\n\nb\n"));
    }
    
    @Test
    public void onLinesOfEmptyStringIsEmpty() {
        Assertions.assertArrayEquals(new String[0], SplittingUtils.onLines(""));
    }
    
    @Test
    public void onLinesGivesNoFinalEmptyLine() {
        Assertions.assertArrayEquals(new String[]{ "a" }, SplittingUtils.onLines("a\n"));
    }
    
    @Test
    public void onLinesOfLoneTerminatorIsOneEmptyLine() {
        Assertions.assertArrayEquals(new String[]{ "" }, SplittingUtils.onLines("\n"));
    }
    
    @Test
    public void onLinesTreatsCarriageReturnLineFeedAsOneTerminator() {
        Assertions.assertArrayEquals(new String[]{ "a", "b" }, SplittingUtils.onLines("a\r\nb"));
    }
    
    @Test
    public void onLengthLeavesTheRestInTheLastChunk() {
        Assertions.assertArrayEquals(new String[]{ "abc", "def", "g" }, SplittingUtils.onLength("abcdefg", 3));
    }
    
    @Test
    public void onLengthKeepsEmojiWhole() {
        String[] expected = { "ab" + SplittingUtilsTest.GRINNING_FACE, "cd" };
        Assertions.assertArrayEquals(expected, SplittingUtils.onLength("ab" + SplittingUtilsTest.GRINNING_FACE + "cd", 3));
    }
    
    @Test
    public void onLengthThrowsOnZero() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.onLength("ab", 0));
    }
    
    @Test
    public void onLengthThrowsOnNegative() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> SplittingUtils.onLength("ab", -1));
    }
    
    @Test
    public void onLengthOfMaximumIsOneChunk() {
        Assertions.assertArrayEquals(new String[]{ "ab" }, SplittingUtils.onLength("ab", Integer.MAX_VALUE));
    }
    
    @Test
    public void atBoundaryBreaksBetweenMatchedNeighbors() {
        Assertions.assertArrayEquals(new String[]{ "aa", "bb", "a" }, SplittingUtils.atBoundary("aabba", (previous, current) -> previous != current));
    }
    
    @Test
    public void atBoundaryKeepsEmojiWhole() {
        String[] expected = { "a", SplittingUtilsTest.GRINNING_FACE, SplittingUtilsTest.GRINNING_FACE };
        Assertions.assertArrayEquals(expected, SplittingUtils.atBoundary("a" + SplittingUtilsTest.GRINNING_FACE + SplittingUtilsTest.GRINNING_FACE, (previous, current) -> true));
    }
    
    @Test
    public void atBoundaryKeepsDeseretLettersWhole() {
        String[] expected = { SplittingUtilsTest.DESERET_CAPITAL_LONG_I, SplittingUtilsTest.DESERET_SMALL_LONG_I };
        Assertions.assertArrayEquals(expected, SplittingUtils.atBoundary(SplittingUtilsTest.DESERET_CAPITAL_LONG_I + SplittingUtilsTest.DESERET_SMALL_LONG_I, (previous, current) -> true));
    }
    
    @Test
    public void atCaseBoundaryBreaksBeforeUppercase() {
        Assertions.assertArrayEquals(new String[]{ "hello", "World" }, SplittingUtils.atCaseBoundary("helloWorld"));
    }
    
    @Test
    public void atCaseBoundaryKeepsAcronymTogether() {
        Assertions.assertArrayEquals(new String[]{ "HTTP", "Server" }, SplittingUtils.atCaseBoundary("HTTPServer"));
    }
    
    @Test
    public void atCaseBoundaryTestsDeseretLettersForCase() {
        String[] expected = { SplittingUtilsTest.DESERET_SMALL_LONG_I, SplittingUtilsTest.DESERET_CAPITAL_LONG_I };
        Assertions.assertArrayEquals(expected, SplittingUtils.atCaseBoundary(SplittingUtilsTest.DESERET_SMALL_LONG_I + SplittingUtilsTest.DESERET_CAPITAL_LONG_I));
    }
    
    @Test
    public void atCaseBoundaryKeepsDeseretAcronymTogether() {
        String acronym = SplittingUtilsTest.DESERET_CAPITAL_LONG_I + SplittingUtilsTest.DESERET_CAPITAL_LONG_I;
        String[] expected = { acronym, SplittingUtilsTest.DESERET_CAPITAL_LONG_I + SplittingUtilsTest.DESERET_SMALL_LONG_I };
        Assertions.assertArrayEquals(expected, SplittingUtils.atCaseBoundary(acronym + SplittingUtilsTest.DESERET_CAPITAL_LONG_I + SplittingUtilsTest.DESERET_SMALL_LONG_I));
    }
    
    @Test
    public void atCaseBoundaryKeepsEmojiWhole() {
        String[] expected = { "hello", "World" + SplittingUtilsTest.GRINNING_FACE };
        Assertions.assertArrayEquals(expected, SplittingUtils.atCaseBoundary("helloWorld" + SplittingUtilsTest.GRINNING_FACE));
    }
    
    @Test
    public void atDigitBoundaryBreaksBetweenDigitsAndOthers() {
        Assertions.assertArrayEquals(new String[]{ "abc", "123", "def" }, SplittingUtils.atDigitBoundary("abc123def"));
    }
    
    @Test
    public void atDigitBoundaryBreaksAtSupplementaryDigit() {
        String[] expected = { "a", SplittingUtilsTest.MATHEMATICAL_BOLD_ONE, "b" };
        Assertions.assertArrayEquals(expected, SplittingUtils.atDigitBoundary("a" + SplittingUtilsTest.MATHEMATICAL_BOLD_ONE + "b"));
    }
    
    @Test
    public void atDigitBoundaryKeepsEmojiWhole() {
        String[] expected = { "12", SplittingUtilsTest.GRINNING_FACE, "3" };
        Assertions.assertArrayEquals(expected, SplittingUtils.atDigitBoundary("12" + SplittingUtilsTest.GRINNING_FACE + "3"));
    }
    
    @Test
    public void intoWordsSplitsAnyConvention() {
        Assertions.assertArrayEquals(new String[]{ "parse", "HTTP", "Response", "v", "2" }, SplittingUtils.intoWords("parseHTTPResponse_v2"));
    }
    
    @Test
    public void intoWordsKeepsDeseretLetters() {
        String[] expected = { "my", SplittingUtilsTest.DESERET_CAPITAL_LONG_I + SplittingUtilsTest.DESERET_SMALL_LONG_I, "x" };
        Assertions.assertArrayEquals(expected, SplittingUtils.intoWords("my" + SplittingUtilsTest.DESERET_CAPITAL_LONG_I + SplittingUtilsTest.DESERET_SMALL_LONG_I + "_x"));
    }
    
    @Test
    public void intoWordsDropsEmoji() {
        Assertions.assertArrayEquals(new String[]{ "hello", "world" }, SplittingUtils.intoWords("hello" + SplittingUtilsTest.GRINNING_FACE + "world"));
    }
    
    @Test
    public void intoWordsBreaksAtSupplementaryDigit() {
        String[] expected = { "v", SplittingUtilsTest.MATHEMATICAL_BOLD_ONE };
        Assertions.assertArrayEquals(expected, SplittingUtils.intoWords("v" + SplittingUtilsTest.MATHEMATICAL_BOLD_ONE));
    }
}
