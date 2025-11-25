package com.lblandi.textana.api.repository;

import com.lblandi.textana.api.entity.AnalysisResultEntity;
import com.lblandi.textana.api.entity.FileAnalysisEntity;
import com.lblandi.textana.api.enumerated.EmotionDetectedEnum;
import com.lblandi.textana.api.enumerated.FileAnalysisStatusEnum;
import com.lblandi.textana.api.response.PaginatedResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.GetItemRequest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Repository
public class DynamoDbFileAnalysisRepository implements FileAnalysisRepository {
    private static final String TABLE_NAME = "textana-file-analysis";

    private final DynamoDbClient dynamoDbClient;

    public DynamoDbFileAnalysisRepository(DynamoDbClient dynamoDbClient) {
        this.dynamoDbClient = dynamoDbClient;
    }

    @Override
    public Optional<FileAnalysisEntity> findByIdentifier(String fileIdentifier) {
        GetItemRequest request = GetItemRequest.builder()
                .tableName(TABLE_NAME)
                .key(Map.of("uuid", AttributeValue.fromS(fileIdentifier)))
                .build();

        Map<String, AttributeValue> item = dynamoDbClient.getItem(request).item();

        if (item == null || item.isEmpty()) {
            log.debug("No analysis found for file identifier: {}", fileIdentifier);
            return Optional.empty();
        }

        return Optional.of(mapToEntity(item));
    }

    @Override
    public PaginatedResponse<FileAnalysisEntity> findAll(String cursor, int limit) {
        return PaginatedResponse.<FileAnalysisEntity>builder().build();
    }

    private FileAnalysisEntity mapToEntity(Map<String, AttributeValue> item) {
        AnalysisResultEntity result = null;

        if (item.containsKey("resume") && item.containsKey("emotionDetected")) {
            result = AnalysisResultEntity.builder()
                    .resume(item.get("resume").s())
                    .emotionDetected(EmotionDetectedEnum.valueOf(item.get("emotionDetected").s()))
                    .build();
        }

        return FileAnalysisEntity.builder()
                .uuid(item.get("uuid").s())
                .status(FileAnalysisStatusEnum.valueOf(item.get("status").s()))
                .result(result)
                .lastStepAt(LocalDateTime.parse(item.get("lastStepAt").s()))
                .build();
    }
}
