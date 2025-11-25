package com.lblandi.textana.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lblandi.textana.api.entity.FileAnalysisEntity;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Optional;

@Getter
@Builder
public class ApiResponse <T> {
    @JsonProperty("success")
    @Builder.Default
    private boolean success = true;

    @JsonProperty("data")
    @Builder.Default
    private T data = null;

    @JsonProperty("error")
    @Builder.Default
    private String error = null;

    @JsonProperty("timestamp")
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    public static <T> ApiResponse<T> ok(T fileAnalysis) {
        return ApiResponse
                .<T>builder()
                .data(fileAnalysis)
                .build();
    }
}
