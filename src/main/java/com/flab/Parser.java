package com.flab;

import java.util.List;
import java.util.Map;

/**
 * Парсер для вычисления математических выражений с использованием
 * метода рекурсивного спуска (recursive descent parsing).
 * 
 * @author Vlad
 * @version 1.0
 */
public class Parser {
    private List<Tokenizer.Token> tokens;
    private int position;
    private Map<String, Double> variables;

    /**
     * Конструктор парсера.
     * 
     * @param tokens список токенов
     * @param variables карта переменных
     */
    public Parser(List<Tokenizer.Token> tokens, Map<String, Double> variables) {
        this.tokens = tokens;
        this.variables = variables;
        this.position = 0;
    }

    /**
     * Парсит выражение и возвращает результат.
     * 
     * @return результат вычисления
     */
    public double parse() {
        double result = parseExpression();
        
        if (position < tokens.size()) {
            throw new IllegalArgumentException("Неожиданный символ в конце выражения");
        }
        
        return result;
    }

    /**
     * Парсит выражение (сложение и вычитание).
     * 
     * @return результат
     */
    private double parseExpression() {
        double result = parseTerm();

        while (position < tokens.size() && isOperator("+", "-")) {
            String operator = getCurrentToken().getValue();
            position++;
            double right = parseTerm();
            
            if (operator.equals("+")) {
                result += right;
            } else {
                result -= right;
            }
        }

        return result;
    }

    /**
     * Парсит операции (умножение, деление, модуль).
     * 
     * @return результат
     */
    private double parseTerm() {
        double result = parseFactor();

        while (position < tokens.size() && isOperator("*", "/", "%")) {
            String operator = getCurrentToken().getValue();
            position++;
            double right = parseFactor();
            
            if (operator.equals("*")) {
                result *= right;
            } else if (operator.equals("/")) {
                if (right == 0) {
                    throw new IllegalArgumentException("Деление на ноль");
                }
                result /= right;
            } else {
                if (right == 0) {
                    throw new IllegalArgumentException("Деление на ноль");
                }
                result %= right;
            }
        }

        return result;
    }

    /**
     * Парсит степень.
     * 
     * @return результат
     */
    private double parseFactor() {
        double result = parseUnary();

        while (position < tokens.size() && isOperator("^")) {
            position++;
            double exponent = parseUnary();
            result = Math.pow(result, exponent);
        }

        return result;
    }

    /**
     * Парсит унарную операцию (унарный минус, плюс).
     * 
     * @return результат
     */
    private double parseUnary() {
        if (position < tokens.size()) {
            Tokenizer.Token token = getCurrentToken();
            
            if (token.getType() == Tokenizer.TokenType.OPERATOR && 
                (token.getValue().equals("-") || token.getValue().equals("+"))) {
                String operator = token.getValue();
                position++;
                double value = parseUnary();
                return operator.equals("-") ? -value : value;
            }
        }

        return parsePrimary();
    }

    /**
     * Парсит первичное выражение.
     * 
     * @return результат
     */
    private double parsePrimary() {
        if (position >= tokens.size()) {
            throw new IllegalArgumentException("Неожиданный конец выражения");
        }

        Tokenizer.Token token = getCurrentToken();

        if (token.getType() == Tokenizer.TokenType.NUMBER) {
            position++;
            try {
                return Double.parseDouble(token.getValue());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Неверный формат числа: " + token.getValue());
            }
        } else if (token.getType() == Tokenizer.TokenType.IDENTIFIER) {
            String varName = token.getValue();
            position++;
            
            if (!variables.containsKey(varName)) {
                throw new IllegalArgumentException("Неизвестная переменная: " + varName);
            }
            
            return variables.get(varName);
        } else if (token.getType() == Tokenizer.TokenType.FUNCTION) {
            return parseFunction();
        } else if (token.getType() == Tokenizer.TokenType.LPAREN) {
            position++;
            double result = parseExpression();
            
            if (position >= tokens.size() || getCurrentToken().getType() != Tokenizer.TokenType.RPAREN) {
                throw new IllegalArgumentException("Ожидается закрывающая скобка ')'");
            }
            
            position++;
            return result;
        } else {
            throw new IllegalArgumentException("Неожиданный токен: " + token.getValue());
        }
    }

    /**
     * Парсит функцию.
     * 
     * @return результат вычисления функции
     */
    private double parseFunction() {
        Tokenizer.Token token = getCurrentToken();
        String functionName = token.getValue();
        position++;

        if (position >= tokens.size() || getCurrentToken().getType() != Tokenizer.TokenType.LPAREN) {
            throw new IllegalArgumentException("Ожидается '(' после функции " + functionName);
        }

        position++;
        
        List<Double> arguments = new java.util.ArrayList<>();
        
        if (position < tokens.size() && getCurrentToken().getType() != Tokenizer.TokenType.RPAREN) {
            arguments.add(parseExpression());
            
            while (position < tokens.size() && getCurrentToken().getType() == Tokenizer.TokenType.COMMA) {
                position++;
                arguments.add(parseExpression());
            }
        }

        if (position >= tokens.size() || getCurrentToken().getType() != Tokenizer.TokenType.RPAREN) {
            throw new IllegalArgumentException("Ожидается закрывающая скобка ')'");
        }

        position++;

        return evaluateFunction(functionName, arguments);
    }

    /**
     * Вычисляет встроенную функцию.
     * 
     * @param functionName имя функции
     * @param arguments аргументы функции
     * @return результат вычисления
     */
    private double evaluateFunction(String functionName, List<Double> arguments) {
        switch (functionName) {
            case "sin":
                validateArgumentCount(functionName, arguments, 1);
                return Math.sin(arguments.get(0));
            case "cos":
                validateArgumentCount(functionName, arguments, 1);
                return Math.cos(arguments.get(0));
            case "tan":
                validateArgumentCount(functionName, arguments, 1);
                return Math.tan(arguments.get(0));
            case "sqrt":
                validateArgumentCount(functionName, arguments, 1);
                if (arguments.get(0) < 0) {
                    throw new IllegalArgumentException("Корень квадратный из отрицательного числа");
                }
                return Math.sqrt(arguments.get(0));
            case "abs":
                validateArgumentCount(functionName, arguments, 1);
                return Math.abs(arguments.get(0));
            case "log":
                validateArgumentCount(functionName, arguments, 1);
                if (arguments.get(0) <= 0) {
                    throw new IllegalArgumentException("Логарифм от числа <= 0");
                }
                return Math.log10(arguments.get(0));
            case "ln":
                validateArgumentCount(functionName, arguments, 1);
                if (arguments.get(0) <= 0) {
                    throw new IllegalArgumentException("Логарифм от числа <= 0");
                }
                return Math.log(arguments.get(0));
            case "exp":
                validateArgumentCount(functionName, arguments, 1);
                return Math.exp(arguments.get(0));
            default:
                throw new IllegalArgumentException("Неизвестная функция: " + functionName);
        }
    }

    /**
     * Проверяет количество аргументов функции.
     * 
     * @param functionName имя функции
     * @param arguments список аргументов
     * @param expectedCount ожидаемое количество аргументов
     */
    private void validateArgumentCount(String functionName, List<Double> arguments, int expectedCount) {
        if (arguments.size() != expectedCount) {
            throw new IllegalArgumentException(
                "Функция " + functionName + " ожидает " + expectedCount + 
                " аргумент(ов), но получено " + arguments.size()
            );
        }
    }

    /**
     * Проверяет токен на оператор.
     * 
     * @param operators операторы для проверки
     * @return true, если текущий токен - это один из указанных операторов
     */
    private boolean isOperator(String... operators) {
        if (position >= tokens.size()) {
            return false;
        }

        Tokenizer.Token token = getCurrentToken();
        
        if (token.getType() != Tokenizer.TokenType.OPERATOR) {
            return false;
        }

        for (String operator : operators) {
            if (token.getValue().equals(operator)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Получает текущий токен.
     * 
     * @return текущий токен
     */
    private Tokenizer.Token getCurrentToken() {
        if (position < tokens.size()) {
            return tokens.get(position);
        }
        return null;
    }
}
