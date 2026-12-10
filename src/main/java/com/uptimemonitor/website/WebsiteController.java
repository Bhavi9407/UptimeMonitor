package com.uptimemonitor.website;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/websites")
public class WebsiteController {

	private final WebsiteService websiteService;

	public WebsiteController(WebsiteService websiteService) {
		this.websiteService = websiteService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Website addWebsite(@RequestBody Website website) {
		return websiteService.addWebsite(website);
	}

	@GetMapping
	public List<Website> getWebsites() {
		return websiteService.getWebsites();
	}
}
