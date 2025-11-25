package com.lblandi.textana.api.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lblandi.textana.api.enumerated.EmotionDetectedEnum;
import com.lblandi.textana.api.enumerated.FileAnalysisStatusEnum;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class FileAnalysisEntity {

    @JsonProperty("file_uuid")
    private String uuid;

    @JsonProperty("file_status")
    private FileAnalysisStatusEnum status;

    @JsonProperty("analysis_result")
    private AnalysisResultEntity result;

    @JsonProperty("last_step_at")
    private LocalDateTime lastStepAt;

    public static FileAnalysisEntity of(String fileIdentifier, String resume, EmotionDetectedEnum emotionDetected) {
        return FileAnalysisEntity.builder()
                .uuid(fileIdentifier)
                .status(FileAnalysisStatusEnum.COMPLETED)
                .result(mapToAnalysisResultEntity(resume, emotionDetected))
                .build();
    }

    private static AnalysisResultEntity mapToAnalysisResultEntity(String resume, EmotionDetectedEnum emotionDetected) {
        return AnalysisResultEntity.builder()
                .emotionDetected(emotionDetected)
                .resume(sanitizeResume(resume))
                .build();
    }

    private static String sanitizeResume(String resume) {
        return resume.replace("\\n", "");
    }
}
