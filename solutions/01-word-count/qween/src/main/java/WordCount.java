import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Exercism: Word Count.
 *
 * Контракт:
 *  - слово — последовательность букв, цифр и подчёркиваний;
 *  - апостроф внутри слова (contractions: don't, you're) не разрывает слово;
 *  - кавычки (') вокруг слова — разделитель, а не часть слова;
 *  - регистр не значим;
 *  - числа считаются словами.
 */
public class WordCount {

    /**
     * Слово = [буквы/цифры/подчёркивание]+, между которыми может стоять апостроф,
     * но апостроф обязан быть ОГРАНИЧЕН символом слова с обеих сторон:
     *   don't      -> одно слово  (апостроф между 'n' и 't')
     *   'large'    -> large       (кавычки не попадают в слово, т.к. матч начинается
     *                              с [A-Za-z0-9_], а заканчивается перед кавычкой)
     *   can't      -> can't       (тот же шаблон, что и у contractions)
     */
    private static final Pattern WORD =
            Pattern.compile("[A-Za-z0-9_]+(?:'[A-Za-z0-9_]+)*");

    public Map<String, Integer> phrase(String phrase) {
        Map<String, Integer> counts = new HashMap<>();
        Matcher matcher = WORD.matcher(phrase.toLowerCase());
        while (matcher.find()) {
            counts.merge(matcher.group(), 1, Integer::sum);
        }
        return counts;
    }
}