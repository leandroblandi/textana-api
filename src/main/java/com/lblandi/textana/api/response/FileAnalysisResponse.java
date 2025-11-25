package com.lblandi.textana.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lblandi.textana.api.entity.AnalysisResultEntity;
import com.lblandi.textana.api.entity.FileAnalysisEntity;
import com.lblandi.textana.api.enumerated.FileAnalysisStatusEnum;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class FileAnalysisResponse {
    @JsonProperty("uuid")
    private String uuid;

    @JsonProperty("status")
    private String status;

    @JsonProperty("result")
    private AnalysisResultResponse result;

    @JsonProperty("last_step")
    private LocalDateTime lastStepAt;


    public static FileAnalysisResponse fromEntity(FileAnalysisEntity entity) {
        if (entity == null) {
            return null;
        }
        return FileAnalysisResponse.builder()
                .uuid(entity.getUuid())
                .status(entity.getStatus().name())
                .result(AnalysisResultResponse.fromEntity(entity.getResult()))
                .lastStepAt(entity.getLastStepAt())
                .build();
    }
}
