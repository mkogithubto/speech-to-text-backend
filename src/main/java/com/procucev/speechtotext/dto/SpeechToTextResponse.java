package com.procucev.speechtotext.dto;

public record SpeechToTextResponse(
        String transcribedText,
        String language,
        Double languageProbability
) {
}