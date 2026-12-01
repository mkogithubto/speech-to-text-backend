package com.procucev.speechtotext.service;

import com.procucev.speechtotext.entity.Transcription;
import com.procucev.speechtotext.repository.TranscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TranscriptionService {

    private final TranscriptionRepository transcriptionRepository;

    public TranscriptionService(
            TranscriptionRepository transcriptionRepository) {
        this.transcriptionRepository = transcriptionRepository;
    }

    // Create transcription
    public Transcription createTranscription(Transcription transcription) {
        return transcriptionRepository.save(transcription);
    }

    // Get all active transcriptions
    public List<Transcription> getAllTranscriptions() {
        return transcriptionRepository.findByDeletedFalse();
    }

    // Get transcription by ID
    public Transcription getTranscriptionById(Long id) {
        return transcriptionRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Transcription not found with ID: " + id
                ));
    }

    // Update transcription
    public Transcription updateTranscription(
            Long id, Transcription updatedTranscription) {

        Transcription existingTranscription = getTranscriptionById(id);

        existingTranscription.setTranscribedText(
                updatedTranscription.getTranscribedText());

        existingTranscription.setLanguage(
                updatedTranscription.getLanguage());

        return transcriptionRepository.save(existingTranscription);
    }

    // Soft delete transcription
    public void deleteTranscription(Long id) {
        Transcription transcription = getTranscriptionById(id);

        transcription.setDeleted(true);

        transcriptionRepository.save(transcription);
    }
}