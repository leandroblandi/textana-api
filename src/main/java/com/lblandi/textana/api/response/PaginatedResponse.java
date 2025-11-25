package com.lblandi.textana.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Getter
@Builder
public class PaginatedResponse <T> {
    @JsonProperty("success")
    @Builder.Default
    private boolean success = true;

    @JsonProperty("data")
    @Builder.Default
    private List<T> items = Collections.emptyList();

    @JsonProperty("total")
    @Builder.Default
    private long total = 0;

    @JsonProperty("cursor")
    @Builder.Default
    private String cursor = null;

    @JsonProperty("timestamp")
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}
