package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

	@Test
	public void testQ1AdditionValidNumbers() {
		System.out.println("Running testQ1AdditionValidNumbers...");
		Assert.assertEquals(Double.valueOf(3.0), MathQuestionService.q1Addition("1", "2"));
		System.out.println("Passed: Q1 addition with valid numbers returned 3.0");
	}

	@Test
	public void testQ1AdditionWithDecimalNumbers() {
		System.out.println("Running testQ1AdditionWithDecimalNumbers...");
		Assert.assertEquals(Double.valueOf(5.5), MathQuestionService.q1Addition("2.5", "3"));
		System.out.println("Passed: Q1 addition with decimal numbers returned 5.5");
	}

	@Test
	public void testQ1AdditionFirstNumberEmpty() {
		System.out.println("Running testQ1AdditionFirstNumberEmpty...");
		Assert.assertNull(MathQuestionService.q1Addition("", "2"));
		System.out.println("Passed: Q1 addition returned null when first number was empty");
	}

	@Test
	public void testQ1AdditionSecondNumberEmpty() {
		System.out.println("Running testQ1AdditionSecondNumberEmpty...");
		Assert.assertNull(MathQuestionService.q1Addition("2", ""));
		System.out.println("Passed: Q1 addition returned null when second number was empty");
	}

	@Test
	public void testQ1AdditionInvalidInput() {
		System.out.println("Running testQ1AdditionInvalidInput...");
		Assert.assertNull(MathQuestionService.q1Addition("abc", "2"));
		System.out.println("Passed: Q1 addition returned null for invalid input");
	}

	@Test
	public void testQ2SubtractionValidNumbers() {
		System.out.println("Running testQ2SubtractionValidNumbers...");
		Assert.assertEquals(Double.valueOf(3.0), MathQuestionService.q2Subtraction("5", "2"));
		System.out.println("Passed: Q2 subtraction with valid numbers returned 3.0");
	}

	@Test
	public void testQ2SubtractionNegativeResult() {
		System.out.println("Running testQ2SubtractionNegativeResult...");
		Assert.assertEquals(Double.valueOf(-3.0), MathQuestionService.q2Subtraction("2", "5"));
		System.out.println("Passed: Q2 subtraction returned negative result -3.0");
	}

	@Test
	public void testQ2SubtractionEmptyInput() {
		System.out.println("Running testQ2SubtractionEmptyInput...");
		Assert.assertNull(MathQuestionService.q2Subtraction("", "5"));
		System.out.println("Passed: Q2 subtraction returned null for empty input");
	}

	@Test
	public void testQ2SubtractionInvalidInput() {
		System.out.println("Running testQ2SubtractionInvalidInput...");
		Assert.assertNull(MathQuestionService.q2Subtraction("hello", "5"));
		System.out.println("Passed: Q2 subtraction returned null for invalid input");
	}

	@Test
	public void testQ3MultiplicationValidNumbers() {
		System.out.println("Running testQ3MultiplicationValidNumbers...");
		Assert.assertEquals(Double.valueOf(12.0), MathQuestionService.q3Multiplication("3", "4"));
		System.out.println("Passed: Q3 multiplication with valid numbers returned 12.0");
	}

	@Test
	public void testQ3MultiplicationWithZero() {
		System.out.println("Running testQ3MultiplicationWithZero...");
		Assert.assertEquals(Double.valueOf(0.0), MathQuestionService.q3Multiplication("0", "4"));
		System.out.println("Passed: Q3 multiplication with zero returned 0.0");
	}

	@Test
	public void testQ3MultiplicationEmptyInput() {
		System.out.println("Running testQ3MultiplicationEmptyInput...");
		Assert.assertNull(MathQuestionService.q3Multiplication("", "4"));
		System.out.println("Passed: Q3 multiplication returned null for empty input");
	}

	@Test
	public void testQ3MultiplicationInvalidInput() {
		System.out.println("Running testQ3MultiplicationInvalidInput...");
		Assert.assertNull(MathQuestionService.q3Multiplication("a", "4"));
		System.out.println("Passed: Q3 multiplication returned null for invalid input");
	}
}