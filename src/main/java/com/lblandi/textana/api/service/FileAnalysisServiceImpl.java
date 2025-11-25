package com.lblandi.textana.api.service;

import com.lblandi.textana.api.entity.FileAnalysisEntity;
import com.lblandi.textana.api.repository.FileAnalysisRepository;
import com.lblandi.textana.api.response.AnalysisResultResponse;
import com.lblandi.textana.api.response.FileAnalysisResponse;
import com.lblandi.textana.api.response.PaginatedResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Slf4j
@Service
class FileAnalysisServiceImpl implements FileAnalysisService {
    private final FileAnalysisRepository fileAnalysisRepository;

    public FileAnalysisServiceImpl(FileAnalysisRepository fileAnalysisRepository) {
        this.fileAnalysisRepository = fileAnalysisRepository;
    }

    @Override
    public Optional<FileAnalysisEntity> getFileAnalysis(String fileIdentifier) {
        log.info("Retrieving analysis for file: {}", fileIdentifier);
        return fileAnalysisRepository.findByIdentifier(fileIdentifier);
    }

    @Override
    public PaginatedResponse<FileAnalysisResponse> getAnalyses(String cursor, Integer limit) {
        log.info("Retrieving analyses with cursor: {} and limit: {}", cursor, limit);

        PaginatedResponse<FileAnalysisEntity> paginatedResponse = fileAnalysisRepository.findAll(cursor, limit);

        List<FileAnalysisResponse> items = paginatedResponse.getItems()
                .stream()
                .map(FileAnalysisResponse::fromEntity)
                .toList();

        return PaginatedResponse.<FileAnalysisResponse>builder()
                .items(items)
                .total(items.size())
                .cursor(paginatedResponse.getCursor())
                .build();
    }
}
