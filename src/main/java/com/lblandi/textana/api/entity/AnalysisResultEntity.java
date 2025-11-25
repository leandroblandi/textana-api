package com.lblandi.textana.api.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lblandi.textana.api.enumerated.EmotionDetectedEnum;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AnalysisResultEntity {

    @JsonProperty("result")
    private String resume;

    @JsonProperty("emotion_detected")
    private EmotionDetectedEnum emotionDetected;
}