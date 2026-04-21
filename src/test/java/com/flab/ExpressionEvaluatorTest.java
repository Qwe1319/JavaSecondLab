package com.flab;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

/**
 * Unit тесты для ExpressionEvaluator.
 * 
 * @author Vlad
 * @version 1.0
 */
public class ExpressionEvaluatorTest {
    private ExpressionEvaluator evaluator;

    /**
     * Инициализация
     */
    @Before
    public void setUp() {
        evaluator = new ExpressionEvaluator();
    }

    @Test
    public void testSimpleAddition() {
        assertEquals(5.0, evaluator.evaluate("2 + 3"), 0.0001);
    }

    @Test
    public void testSimpleSubtraction() {
        assertEquals(1.0, evaluator.evaluate("5 - 4"), 0.0001);
    }

    @Test
    public void testSimpleMultiplication() {
        assertEquals(15.0, evaluator.evaluate("3 * 5"), 0.0001);
    }

    @Test
    public void testSimpleDivision() {
        assertEquals(2.5, evaluator.evaluate("5 / 2"), 0.0001);
    }

    @Test
    public void testModulo() {
        assertEquals(1.0, evaluator.evaluate("5 % 2"), 0.0001);
    }

    @Test
    public void testPower() {
        assertEquals(8.0, evaluator.evaluate("2 ^ 3"), 0.0001);
    }

    @Test
    public void testOperatorPrecedence2() {
        assertEquals(4.0, evaluator.evaluate("10 - 2 * 3"), 0.0001);
    }

    @Test
    public void testOperatorPrecedence3() {
        //32
        assertEquals(32.0, evaluator.evaluate("2 ^ 3 * 4"), 0.0001);
    }

    @Test
    public void testOperatorPrecedence4() {
        //11
        assertEquals(11.0, evaluator.evaluate("2 + 3 ^ 2"), 0.0001);
    }


    @Test
    public void testParentheses1() {
        //20
        assertEquals(20.0, evaluator.evaluate("(2 + 3) * 4"), 0.0001);
    }


    @Test
    public void testNestedParentheses() {
        // ((2 + 3) * 4) / 2 = (5 * 4) / 2 = 20 / 2 = 10
        assertEquals(10.0, evaluator.evaluate("((2 + 3) * 4) / 2"), 0.0001);
    }

    @Test
    public void testUnaryMinusInExpression() {
        assertEquals(-3.0, evaluator.evaluate("2 + -5"), 0.0001);
    }

    @Test
    public void testDoubleUnaryMinus() {
        assertEquals(5.0, evaluator.evaluate("--5"), 0.0001);
    }

    //Тесты функций

    @Test
    public void testSqrtFunction() {
        assertEquals(4.0, evaluator.evaluate("sqrt(16)"), 0.0001);
    }

    @Test
    public void testAbsFunction() {
        assertEquals(5.0, evaluator.evaluate("abs(-5)"), 0.0001);
    }

    @Test
    public void testSinFunction() {
        assertEquals(0.0, evaluator.evaluate("sin(0)"), 0.0001);
    }

    @Test
    public void testCosFunction() {
        assertEquals(1.0, evaluator.evaluate("cos(0)"), 0.0001);
    }

    @Test
    public void testExpFunction() {
        assertEquals(Math.exp(1), evaluator.evaluate("exp(1)"), 0.0001);
    }

    @Test
    public void testLogFunction() {
        assertEquals(1.0, evaluator.evaluate("log(10)"), 0.0001);
    }

    @Test
    public void testLnFunction() {
        assertEquals(1.0, evaluator.evaluate("ln(2.718281828)"), 0.001);
    }

    @Test
    public void testFunctionInExpression() {
        assertEquals(7.0, evaluator.evaluate("sqrt(16) + abs(-3)"), 0.0001);
    }


    @Test
    public void testSingleVariable() {
        evaluator.setVariable("x", 5);
        assertEquals(5.0, evaluator.evaluate("x"), 0.0001);
    }


    @Test
    public void testVariableInExpression() {
        evaluator.setVariable("x", 5);
        assertEquals(13.0, evaluator.evaluate("x + 8"), 0.0001);
    }

    @Test
    public void testVariableWithFunction() {
        evaluator.setVariable("x", 16);
        assertEquals(4.0, evaluator.evaluate("sqrt(x)"), 0.0001);
    }

    @Test
    public void testMultipleVariablesInExpression() {
        evaluator.setVariable("x", 2);
        evaluator.setVariable("y", 3);
        assertEquals(11.0, evaluator.evaluate("x + y * 3"), 0.0001);
    }


    @Test
    public void testGetVariablesInExpression() {
        var variables = evaluator.getVariablesInExpression("x + y * z");
        assertEquals(3, variables.size());
        assertTrue(variables.contains("x"));
        assertTrue(variables.contains("y"));
        assertTrue(variables.contains("z"));
    }

    @Test
    public void testGetVariablesNoVariables() {
        var variables = evaluator.getVariablesInExpression("2 + 3 * 4");
        assertEquals(0, variables.size());
    }

    // ===== Тесты ошибок =====

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyExpression() {
        evaluator.evaluate("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDivisionByZero() {
        evaluator.evaluate("5 / 0");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testModuloByZero() {
        evaluator.evaluate("5 % 0");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnknownVariable() {
        evaluator.evaluate("x + 5");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnknownFunction() {
        evaluator.evaluate("unknown(5)");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testWrongFunctionArgumentCount() {
        evaluator.evaluate("sqrt(2, 3)");
    }

    //Тесты точности с плавающей точкой

    @Test
    public void testFloatingPointNumbers() {
        assertEquals(3.6, evaluator.evaluate("1.2 + 2.4"), 0.0001);
    }

    @Test
    public void testFloatingPointDivision() {
        assertEquals(0.5, evaluator.evaluate("1 / 2"), 0.0001);
    }

    @Test
    public void testComplexFloatingPointExpression() {
        assertEquals(2.8, evaluator.evaluate("1.2 * 2 + 0.4"), 0.0001);
    }

    @Test
    public void testClearVariables() {
        evaluator.setVariable("x", 5);
        evaluator.setVariable("y", 10);
        evaluator.clearVariables();
        assertEquals(0, evaluator.getVariables().size());
    }

    @Test
    public void testGetVariables() {
        evaluator.setVariable("x", 5);
        evaluator.setVariable("y", 10);
        var vars = evaluator.getVariables();
        assertEquals(2, vars.size());
        assertEquals(5.0, (double) vars.get("x"), 0.0001);
        assertEquals(10.0, (double) vars.get("y"), 0.0001);
    }

    @Test
    public void testVariableOverwrite() {
        evaluator.setVariable("x", 5);
        assertEquals(5.0, evaluator.evaluate("x"), 0.0001);
        
        evaluator.setVariable("x", 10);
        assertEquals(10.0, evaluator.evaluate("x"), 0.0001);
    }

    // ===== Тесты пробелов =====

    @Test
    public void testExpressionWithSpaces() {
        assertEquals(5.0, evaluator.evaluate("2 + 3"), 0.0001);
        assertEquals(5.0, evaluator.evaluate("2+3"), 0.0001);
        assertEquals(5.0, evaluator.evaluate("  2  +  3  "), 0.0001);
    }


    @Test
    public void testNegativeNumbers() {
        assertEquals(-5.0, evaluator.evaluate("-5 + 0"), 0.0001);
    }

    @Test
    public void testVerySmallNumbers() {
        assertEquals(0.000001, evaluator.evaluate("0.000001"), 1e-10);
    }

    @Test
    public void testConstantE() {
        evaluator.setVariable("e", Math.E);
        assertEquals(Math.E, evaluator.evaluate("e"), 0.0001);
    }

    @Test
    public void testConstantPi() {
        evaluator.setVariable("pi", Math.PI);
        assertEquals(Math.PI, evaluator.evaluate("pi"), 0.0001);
    }
}
