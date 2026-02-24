package com.example.demo_multipart_4_0_3;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
class DemoMultipart403ApplicationTests {
    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void demo() {
        LinkedMultiValueMap<Object, Object> req = new LinkedMultiValueMap<>();
        for (int i = 0; i < 11; i++) {
            req.add("name" + i, "test" + i);
        }
        org.springframework.http.HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.MULTIPART_FORM_DATA);
        HttpEntity<LinkedMultiValueMap<Object, Object>> httpEntity = new HttpEntity<>(req, httpHeaders);
        ResponseEntity<String> result = restTemplate.postForEntity("http://localhost:" + port + "/demo", httpEntity, String.class);
        assertThat(result.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
    }
}
