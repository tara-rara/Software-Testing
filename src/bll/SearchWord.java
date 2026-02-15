package bll;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import dto.Documents;
import dto.Pages;
import pl.EditorPO;

public class SearchWord {
	private static final Logger LOGGER = LogManager.getLogger(EditorPO.class);

	public static List<String> searchKeyword(String keyword, List<Documents> docs) {
		List<String> results = new ArrayList<>();

		if (keyword == null || keyword.trim().length() < 3) {
			throw new IllegalArgumentException("Search term must be at least 3 characters.");
		}

		String searchLower = keyword.toLowerCase();

		for (Documents doc : docs) {
			for (Pages page : doc.getPages()) {
				String pageContent = page.getPageContent();
				if (pageContent == null)
					continue;

				String contentLower = pageContent.toLowerCase();
				int index = contentLower.indexOf(searchLower);

				while (index != -1) {
					// Get context around the match
					int start = Math.max(0, index - 20);
					int end = Math.min(pageContent.length(), index + keyword.length() + 20);

					String context = pageContent.substring(start, end).replace('\n', ' ').trim();
					results.add(String.format("%s (Page %d): ...%s...",
							doc.getName(), page.getPageNumber(), context));

					LOGGER.info("Match found in {}: Page {}", doc.getName(), page.getPageNumber());

					// Find next occurrence
					index = contentLower.indexOf(searchLower, index + 1);
				}
			}
		}
		return results;
	}
}
