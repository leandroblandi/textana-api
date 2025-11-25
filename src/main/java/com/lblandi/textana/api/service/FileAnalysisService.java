package com.lblandi.textana.api.service;

import com.lblandi.textana.api.entity.FileAnalysisEntity;
import com.lblandi.textana.api.response.FileAnalysisResponse;
import com.lblandi.textana.api.response.PaginatedResponse;

import java.util.Optional;

/**
 * @author lblandi
 * @since 2025-11-25
 */
public interface FileAnalysisService {

    /**
     * Retrieves the analysis information for a file based on its identifier.
     *
     * @param fileIdentifier the unique identifier of the file for which the analysis is to be retrieved
     * @return an Optional containing the FileAnalysisEntity if found; otherwise, an empty Optional
     */
    Optional<FileAnalysisEntity> getFileAnalysis(String fileIdentifier);

    /**
     * Retrieves a paginated list of file analyses.
     *
     * @param cursor the identifier used to fetch the next set of records. Can be null to retrieve the first set.
     * @param limit the maximum number of records to be retrieved in the response. Can be null for the default limit.
     * @return a PaginatedResponse containing a list of FileAnalysisResponse objects and pagination metadata.
     */
    PaginatedResponse<FileAnalysisResponse> getAnalyses(String cursor, Integer limit);
}
