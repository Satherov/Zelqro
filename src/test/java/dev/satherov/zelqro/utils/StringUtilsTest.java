package dev.satherov.zelqro.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

///
/// Checks the case conversions, the formatting and the content checks of [StringUtils].
///
public class StringUtilsTest {
    
    @Test
    public void capitalizeTitlecasesFirstAndLowercasesRest() {
        Assertions.assertEquals("Hello", StringUtils.capitalize("hELLO"));
    }
    
    @Test
    public void capitalizeOfEmptyStringIsEmpty() {
        Assertions.assertEquals("", StringUtils.capitalize(""));
    }
    
    @Test
    public void capitalizeOfSupplementaryLetter() {
        Assertions.assertEquals("𐐀𐐨", StringUtils.capitalize("𐐨𐐀"));
    }
    
    @Test
    public void capitalizeOfTitlecaseDigraph() {
        Assertions.assertEquals("ǅemal", StringUtils.capitalize("ǆEMAL"));
        Assertions.assertEquals("ǅemal", StringUtils.capitalize("Ǆemal"));
    }
    
    @Test
    public void capitalizeFirstLeavesRest() {
        Assertions.assertEquals("HelloWorld", StringUtils.capitalizeFirst("helloWorld"));
        Assertions.assertEquals("HELLO", StringUtils.capitalizeFirst("hELLO"));
        Assertions.assertEquals("", StringUtils.capitalizeFirst(""));
    }
    
    @Test
    public void capitalizeFirstOfSupplementaryLetterAndDigraph() {
        Assertions.assertEquals("𐐀𐐀", StringUtils.capitalizeFirst("𐐨𐐀"));
        Assertions.assertEquals("ǅEMAL", StringUtils.capitalizeFirst("ǆEMAL"));
    }
    
    @Test
    public void uncapitalizeLeavesRest() {
        Assertions.assertEquals("helloWorld", StringUtils.uncapitalize("HelloWorld"));
        Assertions.assertEquals("hELLO", StringUtils.uncapitalize("HELLO"));
        Assertions.assertEquals("", StringUtils.uncapitalize(""));
    }
    
    @Test
    public void uncapitalizeOfSupplementaryLetterAndDigraph() {
        Assertions.assertEquals("𐐨𐐀", StringUtils.uncapitalize("𐐀𐐀"));
        Assertions.assertEquals("ǆemal", StringUtils.uncapitalize("ǅemal"));
    }
    
    @Test
    public void sentenceFormsMatchDocExamples() {
        Assertions.assertEquals("thisIsASentence", StringUtils.toCamelCase("This is a sentence"));
        Assertions.assertEquals("ThisIsASentence", StringUtils.toPascalCase("This is a sentence"));
        Assertions.assertEquals("this_is_a_sentence", StringUtils.toSnakeCase("This is a sentence"));
        Assertions.assertEquals("THIS_IS_A_SENTENCE", StringUtils.toScreamingSnakeCase("This is a sentence"));
        Assertions.assertEquals("this-is-a-sentence", StringUtils.toKebabCase("This is a sentence"));
        Assertions.assertEquals("This-Is-A-Sentence", StringUtils.toTrainCase("This is a sentence"));
        Assertions.assertEquals("This Is A Sentence", StringUtils.toTitleCase("This is a sentence"));
        Assertions.assertEquals("This is a sentence", StringUtils.toSentenceCase("This is a sentence"));
    }
    
    @Test
    public void screamingSnakeCaseMatchesDocExample() {
        Assertions.assertEquals("PARSE_HTTP_RESPONSE", StringUtils.toScreamingSnakeCase("parseHTTPResponse"));
    }
    
    @Test
    public void sentenceFormsConvertBetweenCases() {
        for (String name : new String[]{ "parseHttpResponse", "ParseHTTPResponse", "parse_http_response", "PARSE_HTTP_RESPONSE", "parse-http-response", "Parse-Http-Response", "Parse Http Response", "__parse--http _response " }) {
            Assertions.assertEquals("parseHttpResponse", StringUtils.toCamelCase(name));
            Assertions.assertEquals("ParseHttpResponse", StringUtils.toPascalCase(name));
            Assertions.assertEquals("parse_http_response", StringUtils.toSnakeCase(name));
            Assertions.assertEquals("PARSE_HTTP_RESPONSE", StringUtils.toScreamingSnakeCase(name));
            Assertions.assertEquals("parse-http-response", StringUtils.toKebabCase(name));
            Assertions.assertEquals("Parse-Http-Response", StringUtils.toTrainCase(name));
            Assertions.assertEquals("Parse Http Response", StringUtils.toTitleCase(name));
            Assertions.assertEquals("Parse http response", StringUtils.toSentenceCase(name));
        }
    }
    
    @Test
    public void sentenceFormsKeepDigitsAndPunctuation() {
        Assertions.assertEquals("v2_beta", StringUtils.toSnakeCase("v2 beta"));
        Assertions.assertEquals("V2_BETA", StringUtils.toScreamingSnakeCase("v2 beta"));
        Assertions.assertEquals("Don't Panic", StringUtils.toTitleCase("don't panic"));
        Assertions.assertEquals("minecraft:iron_ingot", StringUtils.toSnakeCase("minecraft:iron_ingot"));
        Assertions.assertEquals("MINECRAFT:IRON_INGOT", StringUtils.toScreamingSnakeCase("minecraft:iron_ingot"));
    }
    
    @Test
    public void wordFormsMatchDocExamples() {
        Assertions.assertEquals("thisIsASentence", StringUtils.toCamelCase("This", "is", "a", "sentence"));
        Assertions.assertEquals("ThisIsASentence", StringUtils.toPascalCase("This", "is", "a", "sentence"));
        Assertions.assertEquals("this_is_a_sentence", StringUtils.toSnakeCase("This", "is", "a", "sentence"));
        Assertions.assertEquals("THIS_IS_A_SENTENCE", StringUtils.toScreamingSnakeCase("This", "is", "a", "sentence"));
        Assertions.assertEquals("this-is-a-sentence", StringUtils.toKebabCase("This", "is", "a", "sentence"));
        Assertions.assertEquals("This-Is-A-Sentence", StringUtils.toTrainCase("This", "is", "a", "sentence"));
        Assertions.assertEquals("This Is A Sentence", StringUtils.toTitleCase("This", "is", "a", "sentence"));
        Assertions.assertEquals("This is a sentence", StringUtils.toSentenceCase("This", "is", "a", "sentence"));
    }
    
    @Test
    public void emptyWordsGiveEmptyString() {
        Assertions.assertEquals("", StringUtils.toCamelCase());
        Assertions.assertEquals("", StringUtils.toPascalCase());
        Assertions.assertEquals("", StringUtils.toSnakeCase());
        Assertions.assertEquals("", StringUtils.toScreamingSnakeCase());
        Assertions.assertEquals("", StringUtils.toKebabCase());
        Assertions.assertEquals("", StringUtils.toTrainCase());
        Assertions.assertEquals("", StringUtils.toTitleCase());
        Assertions.assertEquals("", StringUtils.toSentenceCase());
    }
    
    @Test
    public void blankWordsAreDropped() {
        Assertions.assertEquals("", StringUtils.toCamelCase(" ", "", "\t"));
        Assertions.assertEquals("", StringUtils.toSentenceCase(" ", "", "\t"));
        Assertions.assertEquals("thisIs", StringUtils.toCamelCase(" ", " This ", "", "\tis"));
        Assertions.assertEquals("ThisIs", StringUtils.toPascalCase(" ", " This ", "", "\tis"));
        Assertions.assertEquals("this_is", StringUtils.toSnakeCase(" ", " This ", "", "\tis"));
        Assertions.assertEquals("THIS_IS", StringUtils.toScreamingSnakeCase(" ", " This ", "", "\tis"));
        Assertions.assertEquals("this-is", StringUtils.toKebabCase(" ", " This ", "", "\tis"));
        Assertions.assertEquals("This-Is", StringUtils.toTrainCase(" ", " This ", "", "\tis"));
        Assertions.assertEquals("This Is", StringUtils.toTitleCase(" ", " This ", "", "\tis"));
        Assertions.assertEquals("This is", StringUtils.toSentenceCase(" ", " This ", "", "\tis"));
    }
    
    @Test
    public void wordIsNeverSplitFurther() {
        Assertions.assertEquals("Hello worldFoo", StringUtils.toPascalCase("hello world", "foo"));
        Assertions.assertEquals("hello world_foo", StringUtils.toSnakeCase("hello world", "foo"));
        Assertions.assertEquals("helloworld_foo", StringUtils.toSnakeCase("helloWorld", "foo"));
    }
    
    @Test
    public void blankSentenceGivesEmptyString() {
        Assertions.assertEquals("", StringUtils.toCamelCase(" \t "));
        Assertions.assertEquals("", StringUtils.toPascalCase(" \t "));
        Assertions.assertEquals("", StringUtils.toSnakeCase(" \t "));
        Assertions.assertEquals("", StringUtils.toScreamingSnakeCase(" \t "));
        Assertions.assertEquals("", StringUtils.toKebabCase(" \t "));
        Assertions.assertEquals("", StringUtils.toTrainCase(" \t "));
        Assertions.assertEquals("", StringUtils.toTitleCase(" \t "));
        Assertions.assertEquals("", StringUtils.toSentenceCase(" \t "));
    }
    
    @Test
    public void sentenceSplitsOnAnyWhitespace() {
        String sentence = "  This is\ta sentence ";
        Assertions.assertEquals("thisIsASentence", StringUtils.toCamelCase(sentence));
        Assertions.assertEquals("ThisIsASentence", StringUtils.toPascalCase(sentence));
        Assertions.assertEquals("this_is_a_sentence", StringUtils.toSnakeCase(sentence));
        Assertions.assertEquals("THIS_IS_A_SENTENCE", StringUtils.toScreamingSnakeCase(sentence));
        Assertions.assertEquals("this-is-a-sentence", StringUtils.toKebabCase(sentence));
        Assertions.assertEquals("This-Is-A-Sentence", StringUtils.toTrainCase(sentence));
        Assertions.assertEquals("This Is A Sentence", StringUtils.toTitleCase(sentence));
        Assertions.assertEquals("This is a sentence", StringUtils.toSentenceCase(sentence));
    }
    
    @Test
    public void sentenceCaseCapitalizesFirstWordAndLowercasesRest() {
        Assertions.assertEquals("This is a sentence", StringUtils.toSentenceCase("THIS IS a Sentence"));
        Assertions.assertEquals("This is a sentence", StringUtils.toSentenceCase("tHIS", "IS", "a", "Sentence"));
    }
    
    @Test
    public void isNullOrEmpty() {
        Assertions.assertTrue(StringUtils.isNullOrEmpty(null));
        Assertions.assertTrue(StringUtils.isNullOrEmpty(""));
        Assertions.assertFalse(StringUtils.isNullOrEmpty(" "));
        Assertions.assertFalse(StringUtils.isNullOrEmpty("a"));
    }
    
    @Test
    public void isNullOrBlank() {
        Assertions.assertTrue(StringUtils.isNullOrBlank(null));
        Assertions.assertTrue(StringUtils.isNullOrBlank(""));
        Assertions.assertTrue(StringUtils.isNullOrBlank(" "));
        Assertions.assertFalse(StringUtils.isNullOrBlank("a"));
    }
    
    @Test
    public void formatWithNullArgument() {
        Assertions.assertEquals("value is null", StringUtils.format("value is %s", (Object) null));
    }
}
