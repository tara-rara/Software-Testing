package dto;

import java.util.List;

public class Documents {
	private int id;
	private String name;
	private String originalHash;
	private String sessionHash;
	private String lastModified;
	private String dateCreated;
	private List<Pages> pages;

	public Documents(int id, String name, String originalHash, String sessionHash, String lastModified,
			String dateCreated, List<Pages> pages) {
		this.id = id;
		this.name = name;
		this.originalHash = originalHash;
		this.sessionHash = sessionHash;
		this.lastModified = lastModified;
		this.dateCreated = dateCreated;
		this.pages = pages;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getOriginalHash() {
		return originalHash;
	}

	public String getSessionHash() {
		return sessionHash;
	}

	public String getLastModified() {
		return lastModified;
	}

	public String getDateCreated() {
		return dateCreated;
	}

	public List<Pages> getPages() {
		return pages;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setOriginalHash(String originalHash) {
		this.originalHash = originalHash;
	}

	public void setSessionHash(String sessionHash) {
		this.sessionHash = sessionHash;
	}

	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}

	public void setDateCreated(String dateCreated) {
		this.dateCreated = dateCreated;
	}

	public void setPages(List<Pages> pages) {
		this.pages = pages;
	}

}
