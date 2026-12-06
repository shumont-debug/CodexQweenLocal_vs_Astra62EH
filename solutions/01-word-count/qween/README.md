# 1. Word Count (решение Qween)

## Структура

```
qween/
├── pom.xml                                 # Maven, Java 21, JUnit 5 + AssertJ
└── src/
    ├── main/java/WordCount.java            # решение
    └── test/java/WordCountTest.java        # 14 официальных тестов Exercism + 7 дополнительных
```

## Решение

Один проход регуляркой по фразе в нижнем регистре:

```java
Pattern WORD = Pattern.compile("[A-Za-z0-9_]+(?:'[A-Za-z0-9_]+)*");
```

Счётчики — `HashMap.merge(group, 1, Integer::sum)`.

## Апостроф в `don't` vs кавычки вокруг `'Java'`

Ключевое свойство шаблона: **апостроф допустим только между символами слова** —
часть `(?:'[A-Za-z0-9_]+)*` начинается и заканчивается символом из `[A-Za-z0-9_]`:

- `don't` — апостроф между `n` и `t`, попадает внутрь матча → одно слово `don't`;
- `'Java'` — матч начинается с `J` (кавычка слева отбрасывается движком `find()`),
  а закрывающая кавычка не может закончить матч → слово `java`;
- `can't` и `'can't'` дают один и тот же токен `can't`;
- апострофы на краях (`'Java`, `bar'`) — разделители, т.к. шаблон требует символ
  слова сразу после апострофа.

Регистр нормализуется `toLowerCase()` до сопоставления; числа и подчёркивания —
символы слова; дефис, двоеточие и прочая пунктуация просто разрывают матч.

## Дополнительные тесты

К официальным 14 добавлены случаи, ловящие типичные ошибки:

| Тест | Что ловит |
| --- | --- |
| `apostropheInsideWordVersusQuotesAroundWord` | смешение `'Java'` и `Java's` в одной фразе |
| `leadingAndTrailingApostrophesAreSeparators` | наивный шаблон `[\w']+`, который приклеивает кавычки к словам |
| `uppercaseContraction` | `DON'T` без `toLowerCase` |
| `hyphenSeparatesWords` | дефис как разделитель (`well-known`) |
| `underscoresArePartOfWords` | `one_two` — один токен |
| `emptyPhrase` / `onlyPunctuationAndWhitespace` | пустая строка и строка без слов → пустая карта |

## Запуск

```bash
mvn test
```

или без Maven (JUnit Console Standalone):

```bash
javac -cp "junit-platform-console-standalone.jar;assertj-core.jar" -d classes src/main/java/WordCount.java src/test/java/WordCountTest.java
java -jar junit-platform-console-standalone.jar execute -cp "classes;assertj-core.jar" --select-class WordCountTest
```