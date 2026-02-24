package com.example.demo_multipart_4_0_3.demo;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultipartController {

    @PostMapping("/demo")
    public String demo() {
        return "demo";
    }


}
