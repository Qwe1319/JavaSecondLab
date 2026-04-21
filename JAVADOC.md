# JavaDoc - ExpressionCalculator

## Обзор

ExpressionCalculator содержит следующие основные классы для вычисления математических выражений:

## Структура пакета com.flab

### Main.java

Главный класс приложения с интерактивным интерфейсом командной строки.

```java
public class Main {
    public static void main(String[] args)
    public static void printMenu()
    public static void evaluateExpression()
    public static void setVariable()
    public static void showVariables()
    public static void clearVariables()
    public static void showHelp()
}
```

#### Метод main
- **Сигнатура:** `public static void main(String[] args)`
- **Описание:** Точка входа в приложение. Инициализирует ExpressionEvaluator, отображает меню и обрабатывает пользовательский ввод.
- **Параметры:** `args` - аргументы командной строки (не используются)

#### Метод printMenu
- **Сигнатура:** `private static void printMenu()`
- **Описание:** Выводит основное меню приложения с опциями.

#### Метод evaluateExpression
- **Сигнатура:** `private static void evaluateExpression()`
- **Описание:** Запрашивает у пользователя математическое выражение, определяет переменные, запрашивает их значения и вычисляет результат.

#### Метод setVariable
- **Сигнатура:** `private static void setVariable()`
- **Описание:** Запрашивает имя и значение для новой переменной и устанавливает их.

#### Метод showVariables
- **Сигнатура:** `private static void showVariables()`
- **Описание:** Выводит список всех установленных переменных и их значений.

#### Метод clearVariables
- **Сигнатура:** `private static void clearVariables()`
- **Описание:** Удаляет (очищает) все установленные переменные.

#### Метод showHelp
- **Сигнатура:** `private static void showHelp()`
- **Описание:** Выводит справку по использованию программы (поддерживаемые операторы, функции, примеры).

### ExpressionEvaluator.java

Основной класс для оценки и вычисления математических выражений с поддержкой переменных.

```java
public class ExpressionEvaluator {
    public double evaluate(String expression)
    public void setVariable(String name, double value)
    public Double getVariable(String name)
    public List<String> getVariablesInExpression(String expression)
    public void clearVariables()
    public Map<String, Double> getVariables()
}
```

#### Конструктор
- **Сигнатура:** `public ExpressionEvaluator()`
- **Описание:** Инициализирует оценивател с пустой картой переменных.

#### Метод evaluate
- **Сигнатура:** `public double evaluate(String expression)`
- **Описание:** Вычисляет математическое выражение.
- **Параметры:** 
  - `expression` - строка с математическим выражением
- **Возвращает:** результат вычисления
- **Выбрасывает:** `IllegalArgumentException` при синтаксических ошибках или ошибках вычисления

#### Метод setVariable
- **Сигнатура:** `public void setVariable(String name, double value)`
- **Описание:** Устанавливает значение переменной.
- **Параметры:**
  - `name` - имя переменной
  - `value` - значение переменной

#### Метод getVariable
- **Сигнатура:** `public Double getVariable(String name)`
- **Описание:** Получает значение установленной переменной.
- **Параметры:** `name` - имя переменной
- **Возвращает:** значение переменной или null, если не установлена

#### Метод getVariablesInExpression
- **Сигнатура:** `public List<String> getVariablesInExpression(String expression)`
- **Описание:** Определяет все переменные, используемые в выражении.
- **Параметры:** `expression` - математическое выражение
- **Возвращает:** список уникальных имен переменных

#### Метод clearVariables
- **Сигнатура:** `public void clearVariables()`
- **Описание:** Удаляет все установленные переменные.

#### Метод getVariables
- **Сигнатура:** `public Map<String, Double> getVariables()`
- **Описание:** Возвращает копию карты всех установленных переменных.
- **Возвращает:** неизменяемая карта переменных

### Parser.java

Парсер выражений, использующий метод рекурсивного спуска (recursive descent parsing) для корректного соблюдения приоритета операций.

```java
public class Parser {
    public double parse()
    private double parseExpression()
    private double parseTerm()
    private double parseFactor()
    private double parseUnary()
    private double parsePrimary()
    private double parseFunction()
    private double evaluateFunction(String functionName, List<Double> arguments)
}
```

#### Конструктор
- **Сигнатура:** `public Parser(List<Tokenizer.Token> tokens, Map<String, Double> variables)`
- **Описание:** Инициализирует парсер с листом токенов и картой переменных.

#### Метод parse
- **Сигнатура:** `public double parse()`
- **Описание:** Главный метод парсера. Парсит полное выражение и возвращает результат.
- **Возвращает:** результат вычисления выражения
- **Выбрасывает:** `IllegalArgumentException` при синтаксических ошибках

#### Методы парсинга (иерархия по приоритету)

**parseExpression** (самый низкий приоритет)
- Сигнатура: `private double parseExpression()`
- Описание: Парсит сложение и вычитание (+ -)

**parseTerm**
- Сигнатура: `private double parseTerm()`
- Описание: Парсит умножение, деление и остаток (* / %)

**parseFactor**
- Сигнатура: `private double parseFactor()`
- Описание: Парсит возведение в степень (^)

**parseUnary**
- Сигнатура: `private double parseUnary()`
- Описание: Парсит унарные операции (- +)

**parsePrimary** (самый высокий приоритет)
- Сигнатура: `private double parsePrimary()`
- Описание: Парсит первичные выражения (числа, переменные, функции, скобки)

#### Метод parseFunction
- **Сигнатура:** `private double parseFunction()`
- **Описание:** Парсит вызов функции и её аргументы.

#### Метод evaluateFunction
- **Сигнатура:** `private double evaluateFunction(String functionName, List<Double> arguments)`
- **Описание:** Вычисляет встроенную математическую функцию.
- **Параметры:**
  - `functionName` - имя функции (sin, cos, sqrt, и т.д.)
  - `arguments` - список аргументов функции
- **Возвращает:** результат вычисления функции

### Tokenizer.java

Лексический анализатор (lexer) для разбора выражения на токены.

```java
public class Tokenizer {
    public List<Token> tokenize()
    private Token parseNumber()
    private Token parseIdentifier()
    private boolean isFunctionName(String str)
    private boolean isOperator(char ch)
}
```

#### Конструктор
- **Сигнатура:** `public Tokenizer(String expression)`
- **Описание:** Инициализирует tokenizer с выражением. Автоматически удаляет пробелы.
- **Параметры:** `expression` - математическое выражение

#### Метод tokenize
- **Сигнатура:** `public List<Token> tokenize()`
- **Описание:** Разбирает выражение на токены.
- **Возвращает:** список токенов
- **Выбрасывает:** `IllegalArgumentException` при обнаружении неверных символов

#### Метод parseNumber
- **Сигнатура:** `private Token parseNumber()`
- **Описание:** Парсит число (целое или с плавающей точкой).
- **Возвращает:** токен типа NUMBER

#### Метод parseIdentifier
- **Сигнатура:** `private Token parseIdentifier()`
- **Описание:** Парсит идентификатор (имя переменной или функции).
- **Возвращает:** токен типа IDENTIFIER или FUNCTION

#### Внутренний класс Token
```java
public static class Token {
    public TokenType getType()
    public String getValue()
}
```

Представляет единичный токен с типом и значением.

#### Внутренний класс TokenType (Enum)
```java
public enum TokenType {
    NUMBER,      // Число (целое или с плавающей точкой)
    OPERATOR,    // Оператор (+, -, *, /, %, ^)
    LPAREN,      // Открывающая скобка (
    RPAREN,      // Закрывающая скобка )
    IDENTIFIER,  // Имя переменной
    FUNCTION,    // Имя функции
    COMMA        // Запятая (разделитель аргументов)
}
```

## Примеры использования

### Вычисление простого выражения
```java
ExpressionEvaluator evaluator = new ExpressionEvaluator();
double result = evaluator.evaluate("2 + 3 * 4");
System.out.println(result);  // Output: 14.0
```

### Работа с переменными
```java
ExpressionEvaluator evaluator = new ExpressionEvaluator();
evaluator.setVariable("x", 5);
evaluator.setVariable("y", 3);
double result = evaluator.evaluate("x + y * 2");
System.out.println(result);  // Output: 11.0
```

### Использование функций
```java
ExpressionEvaluator evaluator = new ExpressionEvaluator();
double result1 = evaluator.evaluate("sqrt(16)");
System.out.println(result1);  // Output: 4.0

double result2 = evaluator.evaluate("sin(0) + cos(0)");
System.out.println(result2);  // Output: 1.0
```

### Обработка ошибок
```java
ExpressionEvaluator evaluator = new ExpressionEvaluator();
try {
    evaluator.evaluate("5 / 0");
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());  // Output: Деление на ноль
}
```

## Поддерживаемые операции

### Операторы
- Сложение: `a + b`
- Вычитание: `a - b`
- Умножение: `a * b`
- Деление: `a / b`
- Остаток: `a % b`
- Степень: `a ^ b`

### Функции
- Тригонометрические: `sin(x)`, `cos(x)`, `tan(x)`
- Корень: `sqrt(x)`
- Модуль: `abs(x)`
- Логарифмы: `log(x)` (основание 10), `ln(x)` (натуральный)
- Экспонента: `exp(x)`

### Приоритет операций

Порядок выполнения операций (от высшего к низшему):
1. Скобки `()`
2. Унарные операции `+ -`
3. Функции `sin(x)`, `sqrt(x)`, и т.д.
4. Возведение в степень `^`
5. Умножение, деление, остаток `* / %`
6. Сложение, вычитание `+ -`

## Обработка ошибок

Класс ExpressionEvaluator выбрасывает `IllegalArgumentException` в следующих случаях:

1. **Синтаксические ошибки:**
   - Пустое выражение
   - Неверные символы в выражении
   - Несбалансированные скобки
   - Неожиданный конец выражения

2. **Ошибки вычисления:**
   - Деление на ноль
   - Остаток от деления на ноль
   - Корень из отрицательного числа
   - Логарифм от числа ≤ 0

3. **Ошибки переменных:**
   - Неизвестная переменная
   - Неверное имя переменной

4. **Ошибки функций:**
   - Неизвестная функция
   - Неверное количество аргументов функции

## Версия

1.0.0

## Автор

Vlad
