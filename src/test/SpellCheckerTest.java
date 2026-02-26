package test;

import main.SpellChecker;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	private SpellChecker checker;

	@Before
	void setUp() throws Exception {
		checker = new SpellChecker();
	}


	@Test
	void testCreation() {
		//call method being tested
		int words = checker.getNumberOfWords();
		//verify results using assertions
		assertEquals(0, words);
	}

	@Test
	void testAddWord() {
		
		checker.addWord("hello");
		int words = checker.getNumberOfWords();

		assertEquals(1, words);
	}

	@Test
	void testAlreadyAdded(){

		checker.addWord("hello");
		checker.addWord("hello");
		int words = checker.getNumberOfWords();

		assertEquals(1, words);
	}

	@Test
	void testGetWord() {
		
		checker.addWord("hello");
		String word = checker.getWord(0);

		assertEquals("hello", word);
	}

	@Test
	void testProperlySpelled() {
		
		checker.addWord("hello");
		boolean result = checker.isProperlySpelled(checker.getWord(0));

		assertEquals(true, result);
	}

	@Test
	void testNotProperlySpelled() {
		
		checker.addWord("hello");
		boolean result = checker.isProperlySpelled("world");

		assertEquals(false, result);
	}

	@Test
	void testWordCapitalization1() {
		
		checker.addWord("HelLo");
		boolean result = checker.isProperlySpelled("hello");

		assertEquals(true, result);
	}

	@Test
	void testWordCapitalization2() {
		
		checker.addWord("HELLO");
		boolean result = checker.isProperlySpelled("hello");

		assertEquals(true, result);
	}

	@Test
	void testRecommendationSpelledDifferently() {
		
		checker.addWord("hello");
		checker.addWord("world");
		String recommendation = checker.getRecommendation("hallo");

		assertEquals("hello", recommendation);
	}

	@Test
	void testRecommendationSpelledSame() {
		

		checker.addWord("hello");
		checker.addWord("world");
		String recommendation = checker.getRecommendation("hello");

		assertEquals("hello", recommendation);
	}

	@Test
	void testRemoveWord() {
		

		checker.addWord("hello");
		checker.removeWord("hello");
		int words = checker.getNumberOfWords();

		assertEquals(0, words);
	}

	@Test
	void testRemoveWordNotInDictionary() {
		

		checker.addWord("hello");
		checker.removeWord("world");
		int words = checker.getNumberOfWords();

		assertEquals(1, words);
	}

	@Test
	void testRemoveWordCapitalization() {
		checker.addWord("hello");
		checker.removeWord("HELLO");
		int words = checker.getNumberOfWords();

		assertEquals(0, words);
	}

	@Test
	void testEditWord() {
		checker.addWord("hello");
		checker.editWord("hello", "hallo");
		String word = checker.getWord(0);

		assertEquals("hallo", word);
	}


}
