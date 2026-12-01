package com.procucev.speechtotext.repository;

import com.procucev.speechtotext.entity.Transcription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TranscriptionRepository
        extends JpaRepository<Transcription, Long> {

    List<Transcription> findByDeletedFalse();

    Optional<Transcription> findByIdAndDeletedFalse(Long id);
}