package com.example.demo_multipart_3_5_11.demo;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultiPartController {

    @PostMapping("/demo")
    public String demo(@ModelAttribute MultipartRequest request) {
        return "demo";
    }

    public record MultipartRequest(String name) {}
}
