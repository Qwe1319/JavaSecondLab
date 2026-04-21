package com.flab;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Оценивает и вычисляет математические выражения.
 * Поддерживает переменные, функции и стандартные операторы.
 * 
 * @author Vlad
 * @version 1.0
 */
public class ExpressionEvaluator {
    private Parser parser;
    private Map<String, Double> variables;

    /**
     * Конструктор оценивателя выражений.
     */
    public ExpressionEvaluator() {
        this.variables = new HashMap<>();
    }

    /**
     * Устанавливает значение переменной.
     * 
     * @param name имя переменной
     * @param value значение переменной
     */
    public void setVariable(String name, double value) {
        variables.put(name, value);
    }

    /**
     * Получает значение переменной.
     * 
     * @param name имя переменной
     * @return значение переменной или null, если не установлена
     */
    public Double getVariable(String name) {
        return variables.get(name);
    }

    /**
     * Оценивает выражение и возвращает результат.
     * 
     * @param expression математическое выражение
     * @return результат вычисления
     * @throws IllegalArgumentException если выражение содержит ошибки
     */
    public double evaluate(String expression) {
        try {
            Tokenizer tokenizer = new Tokenizer(expression);
            List<Tokenizer.Token> tokens = tokenizer.tokenize();
            
            if (tokens.isEmpty()) {
                throw new IllegalArgumentException("Выражение пусто");
            }
            
            parser = new Parser(tokens, variables);
            return parser.parse();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("Ошибка при вычислении выражения: " + e.getMessage());
        }
    }

    /**
     * Проверяет, содержит ли выражение переменные.
     * 
     * @param expression математическое выражение
     * @return список переменных в выражении
     */
    public List<String> getVariablesInExpression(String expression) {
        try {
            Tokenizer tokenizer = new Tokenizer(expression);
            List<Tokenizer.Token> tokens = tokenizer.tokenize();
            List<String> foundVariables = new java.util.ArrayList<>();
            
            for (Tokenizer.Token token : tokens) {
                if (token.getType() == Tokenizer.TokenType.IDENTIFIER) {
                    if (!foundVariables.contains(token.getValue())) {
                        foundVariables.add(token.getValue());
                    }
                }
            }
            
            return foundVariables;
        } catch (Exception e) {
            throw new IllegalArgumentException("Ошибка при анализе выражения: " + e.getMessage());
        }
    }

    /**
     * Очищает все установленные переменные.
     */
    public void clearVariables() {
        variables.clear();
    }

    /**
     * Возвращает карту всех установленных переменных.
     * 
     * @return карта переменных
     */
    public Map<String, Double> getVariables() {
        return new HashMap<>(variables);
    }
}
