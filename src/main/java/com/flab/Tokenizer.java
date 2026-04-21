package com.flab;

import java.util.ArrayList;
import java.util.List;

/**
 * Tokenizer для разбора математического выражения на токены.
 * 
 * @author Vlad
 * @version 1.0
 */
public class Tokenizer {
    private String expression;
    private int position;
    private List<Token> tokens;

    /**
     * Конструктор tokenizer.
     * 
     * @param expression математическое выражение для разбора
     */
    public Tokenizer(String expression) {
        this.expression = expression.replaceAll("\\s+", "");
        this.position = 0;
        this.tokens = new ArrayList<>();
    }

    /**
     * Разбирает выражение на токены.
     * 
     * @return список токенов
     * @throws IllegalArgumentException если выражение содержит неверные символы
     */
    public List<Token> tokenize() {
        while (position < expression.length()) {
            char current = expression.charAt(position);

            if (Character.isDigit(current)) {
                tokens.add(parseNumber());
            } else if (Character.isLetter(current)) {
                tokens.add(parseIdentifier());
            } else if (isOperator(current)) {
                tokens.add(new Token(TokenType.OPERATOR, String.valueOf(current)));
                position++;
            } else if (current == '(') {
                tokens.add(new Token(TokenType.LPAREN, "("));
                position++;
            } else if (current == ')') {
                tokens.add(new Token(TokenType.RPAREN, ")"));
                position++;
            } else if (current == ',') {
                tokens.add(new Token(TokenType.COMMA, ","));
                position++;
            } else {
                throw new IllegalArgumentException("Неверный символ: " + current);
            }
        }
        return tokens;
    }

    /**
     * Парсит число.
     * 
     * @return токен NUMBER
     */
    private Token parseNumber() {
        StringBuilder number = new StringBuilder();
        
        while (position < expression.length() && 
               (Character.isDigit(expression.charAt(position)) || expression.charAt(position) == '.')) {
            number.append(expression.charAt(position));
            position++;
        }
        
        return new Token(TokenType.NUMBER, number.toString());
    }

    /**
     * Парсит идентификатор (переменную или функцию).
     * 
     * @return токен IDENTIFIER или FUNCTION
     */
    private Token parseIdentifier() {
        StringBuilder identifier = new StringBuilder();
        
        while (position < expression.length() && 
               (Character.isLetterOrDigit(expression.charAt(position)) || expression.charAt(position) == '_')) {
            identifier.append(expression.charAt(position));
            position++;
        }
        
        String id = identifier.toString();
        
        if (isFunctionName(id)) {
            return new Token(TokenType.FUNCTION, id);
        } else {
            return new Token(TokenType.IDENTIFIER, id);
        }
    }

    /**
     * Проверяет строку на функцию.
     * 
     * @param str строка для проверки
     * @return true, если это функция
     */
    private boolean isFunctionName(String str) {
        return str.matches("sin|cos|tan|sqrt|abs|log|ln|exp");
    }

    /**
     * Проверяет символ на оператор.
     * 
     * @param ch символ для проверки
     * @return true, если это оператор
     */
    private boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%' || ch == '^';
    }

    /**
     * Токен с типом и значением.
     */
    public static class Token {
        private TokenType type;
        private String value;

        /**
         * Конструктор токена.
         * 
         * @param type тип токена
         * @param value значение токена
         */
        public Token(TokenType type, String value) {
            this.type = type;
            this.value = value;
        }

        /**
         * Получает тип токена.
         * 
         * @return тип токена
         */
        public TokenType getType() {
            return type;
        }

        /**
         * Получает значение токена.
         * 
         * @return значение токена
         */
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return "Token(" + type + ", " + value + ")";
        }
    }

    /**
     * Тип токена.
     */
    public enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN, IDENTIFIER, FUNCTION, COMMA
    }
}
