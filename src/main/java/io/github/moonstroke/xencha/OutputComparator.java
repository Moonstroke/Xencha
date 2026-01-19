/* SPDX-FileCopyrightText: 2025 (c) Joachim MARIE <moonstroke+github@live.fr>
 * SPDX-License-Identifier: MIT */
package io.github.moonstroke.xencha;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/**
 * This class encapsulates the operation of comparing two output trees for equality.
 */
public class OutputComparator {

	private final boolean ignoreWhitespaceNodes;
	private final boolean ignoreDifferingNsPrefixes;
	private final boolean ignoreNsDeclarations;


	/**
	 * Construct a new output comparator.
	 *
	 * @param ignoreWhitespaceNodes     Whether to skip whitespace-only text nodes
	 * @param ignoreDifferingNsPrefixes Whether to ignore differences in prefixes for a same namespace
	 * @param ignoreNsDeclarations      Whether to ignore differing namespace declarations
	 */
	public OutputComparator(boolean ignoreWhitespaceNodes, boolean ignoreDifferingNsPrefixes,
	                        boolean ignoreNsDeclarations) {
		this.ignoreWhitespaceNodes = ignoreWhitespaceNodes;
		this.ignoreDifferingNsPrefixes = ignoreDifferingNsPrefixes;
		this.ignoreNsDeclarations = ignoreNsDeclarations;
	}

	/**
	 * Compare the output trees stored in the given objects for equality.
	 *
	 * @param expectedOutput The first tree
	 * @param obtainedOutput The second tree
	 *
	 * @return {@code true} if, and only if, the two trees are recursively equal
	 */
	public boolean areEqual(Source expectedOutput, Result obtainedOutput) {
		Node expectedNode = toDOMSource(expectedOutput).getNode();
		Node obtainedNode = toDOMResult(obtainedOutput).getNode();
		if (!(expectedNode instanceof Document && obtainedNode instanceof Document)) {
			throw new IllegalArgumentException("DOM documents expected");
		}
		return areEqual(((Document) expectedNode).getDocumentElement(), ((Document) obtainedNode).getDocumentElement());
	}

	private static DOMSource toDOMSource(Source source) {
		if (source instanceof DOMSource) {
			return (DOMSource) source;
		}
		// TODO handle other subtypes
		throw new UnsupportedOperationException("Source type not handled: " + source.getClass());
	}

	private static DOMResult toDOMResult(Result result) {
		if (result instanceof DOMResult) {
			return (DOMResult) result;
		}
		// TODO handle other subtypes
		throw new UnsupportedOperationException("Result type not handled: " + result.getClass());
	}

	private boolean areEqual(Node node1, Node node2) {
		if (node1 == node2) {
			return true;
		}
		short node1Type = node1.getNodeType();
		if (node1Type != node2.getNodeType()) {
			return false;
		}
		switch (node1Type) {
		case Node.ELEMENT_NODE:
			return areEqual((Element) node1, (Element) node2);
		case Node.TEXT_NODE:
			return areEqual(node1.getNodeValue(), node2.getNodeValue());
		default:
			throw new UnsupportedOperationException("Unhandled node type: " + node1Type); // TODO?
		}
	}

	private boolean areEqual(Element node1, Element node2) {
		if (!areEqual(node1.getLocalName(), node2.getLocalName())
		    || !areEqual(node1.getNamespaceURI(), node2.getNamespaceURI())
		    || !ignoreDifferingNsPrefixes && !areEqual(node1.getPrefix(), node2.getPrefix())) {
			return false;
		}
		if (node1.hasAttributes()) {
			if (!node2.hasAttributes() && (!ignoreNsDeclarations || !onlyContainsXmlnsDecls(node1.getAttributes()))) {
				return false;
			}
			NamedNodeMap attrs1 = node1.getAttributes();
			NamedNodeMap attrs2 = node2.getAttributes();
			if (!areEqual(attrs1, attrs2)) {
				return false;
			}
		} else if (node2.hasAttributes() && (!ignoreNsDeclarations || !onlyContainsXmlnsDecls(node2.getAttributes()))) {
			return false;
		}
		Node child1 = skipWhitespaceNodes(node1.getFirstChild());
		Node child2 = skipWhitespaceNodes(node2.getFirstChild());
		while (child1 != null && child2 != null) {
			if (!areEqual(child1, child2)) {
				return false;
			}
			child1 = skipWhitespaceNodes(child1.getNextSibling());
			child2 = skipWhitespaceNodes(child2.getNextSibling());
		}
		return (child1 == null) == (child2 == null);
	}

	private static boolean areEqual(String str1, String str2) {
		return str1 == str2 || str1 != null && str1.equals(str2);
	}

	private boolean areEqual(NamedNodeMap attrs1, NamedNodeMap attrs2) {
		int attrs1Length = attrs1.getLength();
		int attrs2Length = attrs2.getLength();
		if (ignoreNsDeclarations) {
			int i1 = 0;
			int i2 = 0;
			Node ithAttr1, ithAttr2;
			do {
				ithAttr1 = attrs1.item(i1);
				while (ithAttr1 != null && areEqual(ithAttr1.getNamespaceURI(), "http://www.w3.org/2000/xmlns/")) {
					ithAttr1 = attrs1.item(++i1);
				}
				ithAttr2 = attrs2.item(i2);
				while (ithAttr2 != null && areEqual(ithAttr2.getNamespaceURI(), "http://www.w3.org/2000/xmlns/")) {
					ithAttr2 = attrs1.item(++i2);
				}
				if (ithAttr1 == null && ithAttr2 == null) {
					break;
				}
				if (ithAttr1 == null || ithAttr2 == null || !areEqual(ithAttr1.getLocalName(), ithAttr2.getLocalName())
				    || !areEqual(ithAttr1.getNamespaceURI(), ithAttr2.getNamespaceURI())
				    || !ignoreDifferingNsPrefixes && !areEqual(ithAttr1.getPrefix(), ithAttr2.getPrefix())
				    || !areEqual(ithAttr1.getNodeValue(), ithAttr2.getNodeValue())) {
					return false;
				}
				++i1;
				++i2;
			} while (i1 < attrs1Length && i2 < attrs2Length);
		} else {
			if (attrs2Length != attrs1Length) {
				return false;
			}
			for (int i = 0; i < attrs1Length; ++i) {
				Node ithAttr1 = attrs1.item(i);
				Node ithAttr2 = attrs2.item(i);
				String nsURI1 = ithAttr1.getNamespaceURI();
				if (!areEqual(nsURI1, ithAttr2.getNamespaceURI())) {
					return false;
				}
				if (!areEqual(ithAttr1.getLocalName(), ithAttr2.getLocalName())) {
					/* Allow different prefix names for namespace declarations */
					return ignoreDifferingNsPrefixes && areEqual(nsURI1, "http://www.w3.org/2000/xmlns/");
				}
				if (!(ignoreDifferingNsPrefixes || areEqual(ithAttr1.getPrefix(), ithAttr2.getPrefix()))
				    || !areEqual(ithAttr1.getNodeValue(), ithAttr2.getNodeValue())) {
					return false;
				}
			}
		}
		return true;
	}

	private static boolean onlyContainsXmlnsDecls(NamedNodeMap attrs) {
		for (int i = 0; i < attrs.getLength(); ++i) {
			if (!areEqual(attrs.item(i).getNamespaceURI(), "http://www.w3.org/2000/xmlns/")) {
				return false;
			}
		}
		return true;
	}

	private Node skipWhitespaceNodes(Node node) {
		if (ignoreWhitespaceNodes) {
			/* Normally, there shouldn't be more than one whitespace text node: they are merged when the DOM is parsed.
			 * However, this may occur if the tree was purposely constructed (and not normalized) */
			while (node != null && node.getNodeType() == Node.TEXT_NODE && node.getNodeValue().isBlank()) {
				node = node.getNextSibling();
			}
		}
		return node;
	}
}
