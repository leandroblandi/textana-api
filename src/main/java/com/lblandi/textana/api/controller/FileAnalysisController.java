package com.lblandi.textana.api.controller;

import com.lblandi.textana.api.entity.AnalysisResultEntity;
import com.lblandi.textana.api.entity.FileAnalysisEntity;
import com.lblandi.textana.api.response.AnalysisResultResponse;
import com.lblandi.textana.api.response.ApiResponse;
import com.lblandi.textana.api.response.FileAnalysisResponse;
import com.lblandi.textana.api.response.PaginatedResponse;
import com.lblandi.textana.api.service.FileAnalysisService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/analyses")
public class FileAnalysisController {
    private final FileAnalysisService fileAnalysisService;

    public FileAnalysisController(FileAnalysisService fileAnalysisService) {
        this.fileAnalysisService = fileAnalysisService;
    }

    @GetMapping
    public ResponseEntity<PaginatedResponse<FileAnalysisResponse>> findAllAnalyses(
            @RequestParam(name = "cursor", required = false) String cursor,
            @RequestParam(name = "limit", required = false, defaultValue = "5") Integer limit) {
        PaginatedResponse<FileAnalysisResponse> response = fileAnalysisService.getAnalyses(cursor, limit);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<ApiResponse<FileAnalysisResponse>> findAnalysisByUuid(
            @PathVariable(name = "uuid") String uuid) {
        var fileAnalysisResponse = FileAnalysisResponse.fromEntity(fileAnalysisService.getFileAnalysis(uuid).orElse(null));
        ApiResponse<FileAnalysisResponse> response = ApiResponse.ok(fileAnalysisResponse);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
