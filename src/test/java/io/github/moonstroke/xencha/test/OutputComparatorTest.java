package io.github.moonstroke.xencha.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import javax.xml.transform.Result;
import javax.xml.transform.Source;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import io.github.moonstroke.xencha.OutputComparator;


class OutputComparatorTest {

	private static Source getSource() {
		throw new UnsupportedOperationException("Not implemented"); // TODO
	}

	private static Result getResult(String testName) {
		throw new UnsupportedOperationException("Not implemented"); // TODO
	}

	@ParameterizedTest
	@CsvSource({
		"true, true, true, true",
		"false, true, true, false",
		"false, true, false, true",
		"false, true, false, false",
		"false, false, true, true",
		"false, false, true, false",
		"false, false, false, true",
		"false, false, false, false"
	})
	void test_prettyVsMini_differentNsPrefix_extraNsDecl(boolean expected, boolean ignoreWhitespaceNodes,
	                                                     boolean ignoreDifferingNsPrefixes,
	                                                     boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		assertEquals(expected, outCmp.areEqual(getSource(),
		                                       getResult("mini_differentNsPrefix_extraNsDecl")));
	}

	@ParameterizedTest
	@CsvSource({
		"true, true, true, true",
		"true, true, true, false",
		"true, true, false, true",
		"true, true, false, false",
		"true, false, true, true",
		"true, false, true, false",
		"true, false, false, true",
		"true, false, false, false"
	})
	void test_identical(boolean expected, boolean ignoreWhitespaceNodes, boolean ignoreDifferingNsPrefixes,
	                    boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		assertEquals(expected, outCmp.areEqual(getSource(),
		                                       getResult("original")));
	}

	@ParameterizedTest
	@CsvSource({
		"true, true, true, true",
		"true, true, true, false",
		"true, true, false, true",
		"true, true, false, false",
		"false, false, true, true",
		"false, false, true, false",
		"false, false, false, true",
		"false, false, false, false"
	})
	void test_mini(boolean expected, boolean ignoreWhitespaceNodes, boolean ignoreDifferingNsPrefixes,
	               boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		assertEquals(expected, outCmp.areEqual(getSource(),
		                                       getResult("mini")));
	}

	@ParameterizedTest
	@CsvSource({
		"true, true, true, true",
		"true, true, true, false",
		"false, true, false, true",
		"false, true, false, false",
		"true, false, true, true",
		"true, false, true, false",
		"false, false, false, true",
		"false, false, false, false"
	})
	void test_differentNsPrefix(boolean expected, boolean ignoreWhitespaceNodes, boolean ignoreDifferingNsPrefixes,
	                            boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		assertEquals(expected, outCmp.areEqual(getSource(),
		                                       getResult("differentNsPrefix")));
	}

	@ParameterizedTest
	@CsvSource({
		"true, true, true, true",
		"false, true, true, false",
		"true, true, false, true",
		"false, true, false, false",
		"true, false, true, true",
		"false, false, true, false",
		"true, false, false, true",
		"false, false, false, false"
	})
	void test_extraNsDecl(boolean expected, boolean ignoreWhitespaceNodes, boolean ignoreDifferingNsPrefixes,
	                    boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		assertEquals(expected, outCmp.areEqual(getSource(),
		                                       getResult("extraNsDecl")));
	}

	@ParameterizedTest
	@CsvSource({
		"true, true, true, true",
		"true, true, true, false",
		"false, true, false, true",
		"false, true, false, false",
		"false, false, true, true",
		"false, false, true, false",
		"false, false, false, true",
		"false, false, false, false"
	})
	void test_mini_differentNsPrefix(boolean expected, boolean ignoreWhitespaceNodes, boolean ignoreDifferingNsPrefixes,
	                                 boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		assertEquals(expected, outCmp.areEqual(getSource(),
		                                       getResult("mini_differentNsPrefix")));
	}

	@ParameterizedTest
	@CsvSource({
		"true, true, true, true",
		"false, true, true, false",
		"true, true, false, true",
		"false, true, false, false",
		"false, false, true, true",
		"false, false, true, false",
		"false, false, false, true",
		"false, false, false, false"
	})
	void test_mini_extraNsDecl(boolean expected, boolean ignoreWhitespaceNodes, boolean ignoreDifferingNsPrefixes,
	                           boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		assertEquals(expected, outCmp.areEqual(getSource(),
		                                       getResult("mini_extraNsDecl")));
	}

	@ParameterizedTest
	@CsvSource({
		"true, true, true, true",
		"false, true, true, false",
		"false, true, false, true",
		"false, true, false, false",
		"true, false, true, true",
		"false, false, true, false",
		"false, false, false, true",
		"false, false, false, false"
	})
	void test_differentNsPrefix_extraNsDecl(boolean expected, boolean ignoreWhitespaceNodes,
	                                        boolean ignoreDifferingNsPrefixes, boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		assertEquals(expected, outCmp.areEqual(getSource(),
		                                       getResult("differentNsPrefix")));
	}
}
