package com.flab;

import java.util.List;
import java.util.Scanner;

/**
 * Главный класс приложения - интерактивный калькулятор для вычисления выражений.
 * 
 * @author Vlad
 */
public class Main {
    private static ExpressionEvaluator evaluator;
    private static Scanner scanner;

    /**
     * Главный метод приложения.
     * 
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        evaluator = new ExpressionEvaluator();
        scanner = new Scanner(System.in);

        System.out.println("Калькулятор математических выражений");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Выберите операцию: ");
            String ch = scanner.nextLine().trim();

            try {
                switch (ch) {
                    case "1":
                        evaluateExpression();
                        break;
                    case "2":
                        setVariable();
                        break;
                    case "3":
                        showVariables();
                        break;
                    case "4":
                        clearVariables();
                        break;
                    case "5":
                        showHelp();
                        break;
                    case "6":
                        running = false;
                        System.out.println("\nРабота завершена.");
                        break;
                    default:
                        System.out.println("✗ Неверная команда. Попробуйте еще раз.\n");
                }
            } catch (Exception e) {
                System.out.println("✗Ошибка: " + e.getMessage() + "\n");
            }
        }

        scanner.close();
    }

    /**
     * Выводит меню приложения.
     */
    private static void printMenu() {
        System.out.println("1. Вычислить выражение");
        System.out.println("2. Установить переменную");
        System.out.println("3. Показать переменные");
        System.out.println("4. Очистить переменные");
        System.out.println("5. Справка");
        System.out.println("6. Выход");
    }

    /**
     * Вычисляет введенное пользователем выражение.
     */
    private static void evaluateExpression() {
        System.out.print("\nВведите выражение: ");
        String expression = scanner.nextLine().trim();

        if (expression.isEmpty()) {
            System.out.println("✗ Выражение не может быть пустым.\n");
            return;
        }

        try {
            List<String> unknownVariables = getUnknownVariables(expression);
            
            if (!unknownVariables.isEmpty()) {
                System.out.println("\nОбнаружены переменные: " + unknownVariables);
                for (String variable : unknownVariables) {
                    System.out.print("Введите значение для " + variable + ": ");
                    try {
                        double value = Double.parseDouble(scanner.nextLine().trim());
                        evaluator.setVariable(variable, value);
                    } catch (NumberFormatException e) {
                        System.out.println("✗ Неверный формат числа.\n");
                        return;
                    }
                }
            }

            double result = evaluator.evaluate(expression);
            System.out.println("\n✓ Результат: " + formatResult(result) + "\n");
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ " + e.getMessage() + "\n");
        }
    }

    /**
     * Получает списк неизвестных переменных в выражении.
     * 
     * @param expression математическое выражение
     * @return список неизвестных переменных
     */
    private static List<String> getUnknownVariables(String expression) {
        List<String> variables = evaluator.getVariablesInExpression(expression);
        List<String> unknown = new java.util.ArrayList<>();
        
        for (String variable : variables) {
            if (evaluator.getVariable(variable) == null) {
                unknown.add(variable);
            }
        }
        
        return unknown;
    }

    /**
     * Устанавливает значение переменной.
     */
    private static void setVariable() {
        System.out.print("\nИмя переменной: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty() || !name.matches("[a-zA-Z_][a-zA-Z0-9_]*")) {
            System.out.println("✗ Неверное имя переменной.\n");
            return;
        }

        System.out.print("Значение переменной: ");
        try {
            double value = Double.parseDouble(scanner.nextLine().trim());
            evaluator.setVariable(name, value);
            System.out.println("✓ Переменная " + name + " = " + value + "\n");
        } catch (NumberFormatException e) {
            System.out.println("✗ Неверный формат числа.\n");
        }
    }

    /**
     * Выводит все установленные переменные
     */
    private static void showVariables() {
        System.out.println();
        if (evaluator.getVariables().isEmpty()) {
            System.out.println("Переменные не установлены.\n");
            return;
        }

        System.out.println("Установленные переменные:");
        for (var entry : evaluator.getVariables().entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + formatResult(entry.getValue()));
        }
        System.out.println();
    }

    /**
     * Очищает все установленные переменные.
     */
    private static void clearVariables() {
        evaluator.clearVariables();
        System.out.println("\n✓ Переменные очищены.\n");
    }

    /**
     * Выводитсправку.
     */
    private static void showHelp() {
        System.out.println("  + (сложение)");
        System.out.println("  - (вычитание)");
        System.out.println("  * (умножение)");
        System.out.println("  / (деление)");
        System.out.println("  % (остаток от деления)");
        System.out.println("  ^ (возведение в степень)");
        System.out.println("\nПоддерживаемые функции:");
        System.out.println("  sin(x), cos(x), tan(x)");
        System.out.println("  sqrt(x) - корень квадратный");
        System.out.println("  abs(x) - модуль");
        System.out.println("  log(x) - логарифм по основанию 10");
        System.out.println("  ln(x) - натуральный логарифм");
        System.out.println("  exp(x) - e в степени x");
    }

    /**
     * Форматирует результат для вывода.
     * 
     * @param value значение для форматирования
     * @return отформатированная строка
     */
    private static String formatResult(double value) {
        if (value == (long) value) {
            return String.format("%d", (long) value);
        } else {
            return String.format("%.6f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
        }
    }
}
