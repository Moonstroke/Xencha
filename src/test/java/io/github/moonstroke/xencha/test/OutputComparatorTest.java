package io.github.moonstroke.xencha.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import io.github.moonstroke.xencha.OutputComparator;


class OutputComparatorTest {

	private static final DocumentBuilder PARSER;

	static {
		try {
			DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
			documentBuilderFactory.setNamespaceAware(true);
			PARSER = documentBuilderFactory.newDocumentBuilder();
		} catch (ParserConfigurationException e) {
			throw new ExceptionInInitializerError(e);
		}
	}


	private static Node parseTestFile(String fileName) {
		try (InputStream inStr = OutputComparatorTest.class.getResourceAsStream(fileName)) {
			return PARSER.parse(inStr);
		} catch (IOException | SAXException e) {
			fail(e);
			return null; // Will never be reached
		}
	}

	private static Node parseString(String str) {
		try {
			return PARSER.parse(new InputSource(new StringReader(str)));
		} catch (SAXException | IOException e) {
			fail(e);
			return null; // Never reached
		}
	}

	private static Source getSource() {
		return new DOMSource(parseTestFile("original.xml"));
	}

	private static Source getSourceFromString(String str) {
		return new DOMSource(parseString(str));
	}

	private static Result getResult(String testName) {
		return new DOMResult(parseTestFile(testName + ".xml"));
	}

	private static Result getResultFromString(String str) {
		return new DOMResult(parseString(str));
	}


	@Nested
	class BasicData {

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
			assertEquals(expected, outCmp.areEqual(getSource(), getResult("differentNsPrefix_extraNsDecl")));
		}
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
	void test_noAttrs_vs_xmlnsDecl(boolean expected, boolean ignoreWhitespaceNodes,
	                               boolean ignoreDifferingNsPrefixes, boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		String xml1 = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
				+ "<root>"
				+ "<childElement>"
				+ "<text>This is a test XML string.</text>"
				+ "</childElement>"
				+ "</root>";
		String xml2 = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
				+ "<root xmlns:unused-namespace=\"http://example.com/unused-namespace\">"
				+ "<childElement>"
				+ "<text>This is a test XML string.</text>"
				+ "</childElement>"
				+ "</root>";
		assertEquals(expected, outCmp.areEqual(getSourceFromString(xml1), getResultFromString(xml2)));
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
	void test_noAttrs_vs_xmlnsDecls(boolean expected, boolean ignoreWhitespaceNodes,
	                                boolean ignoreDifferingNsPrefixes, boolean ignoreNsDeclarations) {
		OutputComparator outCmp = new OutputComparator(ignoreWhitespaceNodes, ignoreDifferingNsPrefixes,
		                                               ignoreNsDeclarations);
		String xml1 = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
				+ "<root>"
				+ "<childElement>"
				+ "<text>This is a test XML string.</text>"
				+ "</childElement>"
				+ "</root>";
		String xml2 = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
				+ "<root xmlns:unused-namespace=\"http://example.com/unused-namespace\""
				+ " xmlns:unused-namespace2=\"http://example.com/unused-namespace2\">"
				+ "<childElement>"
				+ "<text>This is a test XML string.</text>"
				+ "</childElement>"
				+ "</root>";
		assertEquals(expected, outCmp.areEqual(getSourceFromString(xml1), getResultFromString(xml2)));
	}
}
