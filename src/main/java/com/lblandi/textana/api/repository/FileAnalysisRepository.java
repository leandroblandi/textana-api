package com.lblandi.textana.api.repository;

import com.lblandi.textana.api.entity.FileAnalysisEntity;
import com.lblandi.textana.api.response.PaginatedResponse;

import java.util.Optional;

/**
 * @author lblandi
 * @since 2025-11-25
 */
public interface FileAnalysisRepository {

    /**
     * Retrieves a {@link FileAnalysisEntity} based on the provided file identifier.
     *
     * @param fileIdentifier the unique identifier of the file whose analysis is to be retrieved
     * @return an {@code Optional} containing the {@code FileAnalysisEntity} if found, or an empty {@code Optional} if no entity matches the identifier
     */
    Optional<FileAnalysisEntity> findByIdentifier(String fileIdentifier);

    /**
     * Retrieves a paginated list of {@code FileAnalysisEntity} objects.
     *
     * @param cursor a string representing the position to start retrieving records; used for pagination
     * @param limit the maximum number of records to retrieve
     * @return a {@code PaginatedResponse} containing a list of {@code FileAnalysisEntity} objects
     *         along with pagination metadata such as total count and next cursor
     */
    PaginatedResponse<FileAnalysisEntity> findAll(String cursor, int limit);
}
