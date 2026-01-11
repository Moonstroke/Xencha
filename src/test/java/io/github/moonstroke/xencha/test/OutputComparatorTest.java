package io.github.moonstroke.xencha.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.w3c.dom.Node;

import io.github.moonstroke.xencha.OutputComparator;


class OutputComparatorTest {

	private static Node parseTestFile(String fileName) {
		throw new UnsupportedOperationException("Not implemented"); // TODO
	}

	private static Source getSource() {
		return new DOMSource(parseTestFile("original.xml"));
	}

	private static Result getResult(String testName) {
		return new DOMResult(parseTestFile(testName + ".xml"));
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
		assertEquals(expected, outCmp.areEqual(getSource(), getResult("mini_differentNsPrefix_extraNsDecl")));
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
		assertEquals(expected, outCmp.areEqual(getSource(), getResult("original")));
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
		assertEquals(expected, outCmp.areEqual(getSource(), getResult("mini")));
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
		assertEquals(expected, outCmp.areEqual(getSource(), getResult("differentNsPrefix")));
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
		assertEquals(expected, outCmp.areEqual(getSource(), getResult("extraNsDecl")));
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
		assertEquals(expected, outCmp.areEqual(getSource(), getResult("mini_differentNsPrefix")));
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
		assertEquals(expected, outCmp.areEqual(getSource(), getResult("mini_extraNsDecl")));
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
		assertEquals(expected, outCmp.areEqual(getSource(), getResult("differentNsPrefix")));
	}
}
