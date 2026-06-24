package com.example.testspringbootapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Files;
import java.nio.file.Path;

@RestController
class TestController {

    @GetMapping("/")
    String home() {
        return "Spring Boot test app is running";
    }

    @GetMapping("/hello")
    String hello(@RequestParam(name = "name", required = false) String name) {
        return "Hello " + (name == null ? "world" : name);
    }

    @GetMapping("/search")
    String search(@RequestParam(name = "q", required = false) String q) {
        return "Search query: " + q;
    }

    @GetMapping("/file")
    String file(@RequestParam(name = "path", required = false) String path) {
        return "Requested file path: " + path;
    }

    @GetMapping("/read-file")
    String readFile(@RequestParam(name = "path") String path) throws Exception {
        return Files.readString(Path.of(path));
    }
}
