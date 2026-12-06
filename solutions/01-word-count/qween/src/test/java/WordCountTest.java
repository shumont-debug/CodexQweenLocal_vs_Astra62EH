import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class WordCountTest {

    // --- Официальные тесты Exercism (track java, word-count) ---

    @Test
    @DisplayName("count one word")
    public void countOneWord() {
        assertThat(new WordCount().phrase("word"))
                .isEqualTo(Map.of("word", 1));
    }

    @Test
    @DisplayName("count one of each word")
    public void countOneOfEachWord() {
        assertThat(new WordCount().phrase("one of each"))
                .isEqualTo(Map.of("one", 1, "of", 1, "each", 1));
    }

    @Test
    @DisplayName("multiple occurrences of a word")
    public void multipleOccurrencesOfAWord() {
        assertThat(new WordCount().phrase("one fish two fish red fish blue fish"))
                .isEqualTo(Map.of(
                        "one", 1,
                        "fish", 4,
                        "two", 1,
                        "red", 1,
                        "blue", 1
                ));
    }

    @Test
    @DisplayName("handles cramped lists")
    public void handlesCrampedLists() {
        assertThat(new WordCount().phrase("one,two,three"))
                .isEqualTo(Map.of("one", 1, "two", 1, "three", 1));
    }

    @Test
    @DisplayName("handles expanded lists")
    public void handlesExpandedLists() {
        assertThat(new WordCount().phrase("one,\ntwo,\nthree"))
                .isEqualTo(Map.of("one", 1, "two", 1, "three", 1));
    }

    @Test
    @DisplayName("ignore punctuation")
    public void ignorePunctuation() {
        assertThat(new WordCount().phrase("car: carpet as java: javascript!!&@$%^&"))
                .isEqualTo(Map.of(
                        "car", 1,
                        "carpet", 1,
                        "as", 1,
                        "java", 1,
                        "javascript", 1
                ));
    }

    @Test
    @DisplayName("include numbers")
    public void includeNumbers() {
        assertThat(new WordCount().phrase("testing, 1, 2 testing"))
                .isEqualTo(Map.of("testing", 2, "1", 1, "2", 1));
    }

    @Test
    @DisplayName("normalize case")
    public void normalizeCase() {
        assertThat(new WordCount().phrase("go Go GO Stop stop"))
                .isEqualTo(Map.of("go", 3, "stop", 2));
    }

    @Test
    @DisplayName("with apostrophes")
    public void withApostrophes() {
        assertThat(new WordCount().phrase("'First: don't laugh. Then: don't cry. You're getting it.'"))
                .isEqualTo(Map.of(
                        "first", 1,
                        "don't", 2,
                        "laugh", 1,
                        "then", 1,
                        "cry", 1,
                        "you're", 1,
                        "getting", 1,
                        "it", 1
                ));
    }

    @Test
    @DisplayName("with quotations")
    public void withQuotations() {
        assertThat(new WordCount().phrase("Joe can't tell between 'large' and large."))
                .isEqualTo(Map.of(
                        "joe", 1,
                        "can't", 1,
                        "tell", 1,
                        "between", 1,
                        "large", 2,
                        "and", 1
                ));
    }

    @Test
    @DisplayName("substrings from the beginning")
    public void substringsFromTheBeginning() {
        assertThat(new WordCount().phrase("Joe can't tell between app, apple and a."))
                .isEqualTo(Map.of(
                        "joe", 1,
                        "can't", 1,
                        "tell", 1,
                        "between", 1,
                        "app", 1,
                        "apple", 1,
                        "and", 1,
                        "a", 1
                ));
    }

    @Test
    @DisplayName("multiple spaces not detected as a word")
    public void multipleSpacesNotDetectedAsAWord() {
        assertThat(new WordCount().phrase(" multiple   whitespaces"))
                .isEqualTo(Map.of("multiple", 1, "whitespaces", 1));
    }

    @Test
    @DisplayName("alternating word separators not detected as a word")
    public void alternatingWordSeparatorsNotDetectedAsAWord() {
        assertThat(new WordCount().phrase(",\n,one,\n ,two \n 'three'"))
                .isEqualTo(Map.of("one", 1, "two", 1, "three", 1));
    }

    @Test
    @DisplayName("quotation for word with apostrophe")
    public void quotationForWordWithApostrophe() {
        assertThat(new WordCount().phrase("can, can't, 'can't'"))
                .isEqualTo(Map.of("can", 1, "can't", 2));
    }

    // --- Дополнительные случаи (ответ на вопрос из README:
    //     как отличить апостроф в don't от кавычек вокруг 'Java') ---

    @Test
    @DisplayName("apostrophe between letters stays, quotes around word don't")
    public void apostropheInsideWordVersusQuotesAroundWord() {
        // 'Java' — кавычки-разделители по краям; Java's — contraction внутри слова.
        assertThat(new WordCount().phrase("'Java' and Java's own 'Java'"))
                .isEqualTo(Map.of("java", 2, "java's", 1, "and", 1, "own", 1));
    }

    @Test
    @DisplayName("leading and trailing apostrophes are separators")
    public void leadingAndTrailingApostrophesAreSeparators() {
        // Апостроф в начале/конце слова (не между буквами) — разделитель.
        assertThat(new WordCount().phrase("'Java bar' baz"))
                .isEqualTo(Map.of("java", 1, "bar", 1, "baz", 1));
    }

    @Test
    @DisplayName("uppercase contraction")
    public void uppercaseContraction() {
        assertThat(new WordCount().phrase("DON'T stop"))
                .isEqualTo(Map.of("don't", 1, "stop", 1));
    }

    @Test
    @DisplayName("hyphen separates words")
    public void hyphenSeparatesWords() {
        assertThat(new WordCount().phrase("well-known"))
                .isEqualTo(Map.of("well", 1, "known", 1));
    }

    @Test
    @DisplayName("underscores are part of words")
    public void underscoresArePartOfWords() {
        assertThat(new WordCount().phrase("one_two three_two"))
                .isEqualTo(Map.of("one_two", 1, "three_two", 1));
    }

    @Test
    @DisplayName("empty phrase")
    public void emptyPhrase() {
        assertThat(new WordCount().phrase("")).isEmpty();
    }

    @Test
    @DisplayName("only punctuation and whitespace")
    public void onlyPunctuationAndWhitespace() {
        assertThat(new WordCount().phrase(" \t\n' ,,, !?;:  ")).isEmpty();
    }
}