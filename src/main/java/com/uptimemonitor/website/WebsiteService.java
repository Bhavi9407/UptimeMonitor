package com.uptimemonitor.website;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WebsiteService {

	private final WebsiteRepository websiteRepository;

	public WebsiteService(WebsiteRepository websiteRepository) {
		this.websiteRepository = websiteRepository;
	}

	public Website addWebsite(Website website) {
		return websiteRepository.save(website);
	}

	public List<Website> getWebsites() {
		return websiteRepository.findAll();
	}
}
