package com.procucev.speechtotext.service;

import com.procucev.speechtotext.dto.SpeechToTextResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class SpeechToTextClient {

    private final RestClient restClient;

//    public SpeechToTextClient(
//            RestClient.Builder restClientBuilder,
//            @Value("${speech-to-text.service-url}") String serviceUrl) {
//
//        this.restClient = restClientBuilder
//                .baseUrl(serviceUrl)
//                .build();
//    }

    public SpeechToTextClient(
            @Value("${speech-to-text.service-url}") String serviceUrl) {
        this.restClient = RestClient.create(serviceUrl);
    }

    public SpeechToTextResponse transcribe(MultipartFile file) throws IOException {

        ByteArrayResource audioResource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename() != null
                        ? file.getOriginalFilename()
                        : "audio.wav";
            }
        };

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", audioResource);

        return restClient.post()
                .uri("/transcribe")
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(body)
                .retrieve()
                .body(SpeechToTextResponse.class);
    }
}