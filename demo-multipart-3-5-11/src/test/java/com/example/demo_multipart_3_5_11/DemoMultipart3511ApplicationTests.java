package com.example.demo_multipart_3_5_11;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalManagementPort;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DemoMultipart3511ApplicationTests {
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
