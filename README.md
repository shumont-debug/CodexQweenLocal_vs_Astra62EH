# Задачи по Java на Exercism

В каталоге каждой задачи есть подпапки `astra/` и `qween/`. Как выбрать папку для проекта, описано в [agent.md](agent.md).

| № | Задача | Что проверяет | Вопрос или мини-доработка | Каталог решения |
| --- | --- | --- | --- | --- |
| 1 | [Word Count](https://exercism.org/tracks/java/exercises/word-count) | Строки, `Map`, точность чтения требований | Как различить апостроф внутри `don't` и кавычки вокруг `'Java'`? Какие случаи стоит добавить в тесты? | [01-word-count](solutions/01-word-count/) |
| 2 | [Clock](https://exercism.org/tracks/java/exercises/clock) | Моделирование объекта, нормализация времени, `equals` и `hashCode` | Что произойдёт, если использовать `Clock` как ключ в `HashMap`, а затем изменить время? | [02-clock](solutions/02-clock/) |
| 3 | [List Ops](https://exercism.org/tracks/java/exercises/list-ops) | Generics, `Function` и `BiFunction`, контракты коллекций | Реализовать `map` и `foldLeft`. Показать на вычитании, почему для свёртки важен порядок. | [03-list-ops](solutions/03-list-ops/) |
| 4 | [Grep](https://exercism.org/tracks/java/exercises/grep) | Файловый ввод-вывод, управление ресурсами, обработка ошибок | Как читать файл на несколько гигабайт? Что должен получить вызывающий код, если второй файл недоступен? | [04-grep](solutions/04-grep/) |
| 5 | [Knapsack](https://exercism.org/tracks/java/exercises/knapsack) | Алгоритмы, динамическое программирование, оценка времени и памяти | Привести контрпример для жадного выбора и объяснить, от каких параметров зависит сложность решения. | [05-knapsack](solutions/05-knapsack/) |
| 6 | [Bowling](https://exercism.org/tracks/java/exercises/bowling) | Моделирование состояния, бизнес-правила, тестирование границ | Как проверить десятый фрейм со страйком и попытку броска после завершения игры? | [06-bowling](solutions/06-bowling/) |
| 7 | [Bank Account](https://exercism.org/tracks/java/exercises/bank-account) | Многопоточность, атомарность, инварианты | На счёте 100, два потока одновременно снимают по 80. Как гарантировать один успешный вызов и остаток 20? | [07-bank-account](solutions/07-bank-account/) |
| 8 | [React](https://exercism.org/tracks/java/exercises/react) | Граф зависимостей, порядок пересчёта, колбэки | Две ветки графа сходятся в одной ячейке. Как уведомить подписчика один раз, когда итоговое значение уже вычислено? | [08-react](solutions/08-react/) |
| 9 | [Ledger](https://exercism.org/tracks/java/exercises/ledger) | Чтение чужого кода, рефакторинг, сохранение поведения | Показать первый небольшой рефакторинг и объяснить, какой тест поймает изменение формата даты или суммы. | [09-ledger](solutions/09-ledger/) |
| 10 | [REST API](https://exercism.org/tracks/java/exercises/rest-api) | Контракт API, JSON, моделирование взаимных долгов | Как обработать повтор запроса после таймаута, чтобы долг не задвоился? Что должно обновляться в одной транзакции? | [10-rest-api](solutions/10-rest-api/) |
