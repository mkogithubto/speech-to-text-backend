package com.procucev.speechtotext.controller;

import com.procucev.speechtotext.entity.Transcription;
import com.procucev.speechtotext.service.TranscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.procucev.speechtotext.dto.SpeechToTextResponse;
import com.procucev.speechtotext.service.SpeechToTextClient;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api/transcriptions")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://speech-to-text-frontend-2k02.onrender.com"
})
public class TranscriptionController {

    private final TranscriptionService transcriptionService;

    private final SpeechToTextClient speechToTextClient;

    public TranscriptionController(
            TranscriptionService transcriptionService,
            SpeechToTextClient speechToTextClient) {

        this.transcriptionService = transcriptionService;
        this.speechToTextClient = speechToTextClient;
    }

    // Create transcription
    @PostMapping
    public ResponseEntity<Transcription> createTranscription(
            @RequestBody Transcription transcription) {

        Transcription created =
                transcriptionService.createTranscription(transcription);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping(value = "/audio", consumes = "multipart/form-data")
    public ResponseEntity<Transcription> transcribeAudio(
            @RequestParam("file") MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        SpeechToTextResponse result = speechToTextClient.transcribe(file);

        Transcription transcription = new Transcription();
        transcription.setTranscribedText(result.transcribedText());
        transcription.setLanguage(result.language());

        Transcription saved =
                transcriptionService.createTranscription(transcription);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Get all active transcriptions
    @GetMapping
    public ResponseEntity<List<Transcription>> getAllTranscriptions() {
        return ResponseEntity.ok(
                transcriptionService.getAllTranscriptions());
    }

    // Get transcription by ID
    @GetMapping("/{id}")
    public ResponseEntity<Transcription> getTranscriptionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                transcriptionService.getTranscriptionById(id));
    }

    // Update transcription
    @PutMapping("/{id}")
    public ResponseEntity<Transcription> updateTranscription(
            @PathVariable Long id,
            @RequestBody Transcription transcription) {

        return ResponseEntity.ok(
                transcriptionService.updateTranscription(id, transcription));
    }

    // Soft delete transcription
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTranscription(
            @PathVariable Long id) {

        transcriptionService.deleteTranscription(id);
        return ResponseEntity.noContent().build();
    }
}