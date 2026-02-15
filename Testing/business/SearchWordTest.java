package business;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import bll.SearchWord;
import java.util.ArrayList;
import java.util.List;
import dto.Documents;
import dto.Pages;

public class SearchWordTest {

    private List<Documents> testDocs;

    @BeforeEach
    public void setUp() {
        testDocs = new ArrayList<>();

        Pages page = new Pages(1, 1, 1, "This is a test content with the word Arabic and some other words.");
        List<Pages> pages = new ArrayList<>();
        pages.add(page);

        Documents doc = new Documents(1, "TestDoc", "hash", "sessionHash", "2026-02-15", "2026-02-15", pages);
        testDocs.add(doc);
    }

    @Test
    @DisplayName("Positive Path: Search existing word")
    public void testSearchExistingWord() {
        List<String> results = SearchWord.searchKeyword("Arabic", testDocs);
        assertFalse(results.isEmpty(), "Should find at least one result");
        assertTrue(results.get(0).contains("Arabic"), "Result should contain the matching word");
        assertTrue(results.get(0).contains("Page 1"), "Result should contain page information");
    }

    @Test
    @DisplayName("Negative Path: Search non-existing word")
    public void testSearchNonExistingWord() {
        List<String> results = SearchWord.searchKeyword("NotFound", testDocs);
        assertTrue(results.isEmpty(), "Should not find results for non-existing word");
    }

    @Test
    @DisplayName("Boundary Path: Search word with less than 3 letters")
    public void testSearchShortWord() {
        assertThrows(IllegalArgumentException.class, () -> {
            SearchWord.searchKeyword("ab", testDocs);
        });
    }

    @Test
    @DisplayName("Case Insensitive Search")
    public void testCaseInsensitiveSearch() {
        List<String> results = SearchWord.searchKeyword("arabic", testDocs);
        assertFalse(results.isEmpty(), "Should be case-insensitive");
        assertTrue(results.get(0).toLowerCase().contains("arabic"));
    }
}