package mmm.demo.controller;

import com.fasterxml.jackson.databind.JsonNode;
import mmm.demo.service.NewsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @GetMapping("/news")
    public ResponseEntity<List<JsonNode>> getCryptoNews() throws Exception {
        return ResponseEntity.ok(newsService.getCleanCryptoNews());
    }
}
