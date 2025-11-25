package com.lblandi.textana.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lblandi.textana.api.entity.AnalysisResultEntity;
import com.lblandi.textana.api.enumerated.EmotionDetectedEnum;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@Getter
@Builder
public class AnalysisResultResponse {
    @JsonProperty("resume")
    private String resume;

    @JsonProperty("emotion_detected")
    private String emotionDetected;

    public static AnalysisResultResponse fromEntity(AnalysisResultEntity entity) {
        return AnalysisResultResponse.builder()
                .emotionDetected(entity.getEmotionDetected().name())
                .resume(entity.getResume())
                .build();
    }
}
