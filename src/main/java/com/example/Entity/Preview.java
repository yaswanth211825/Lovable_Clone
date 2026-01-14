package com.example.Entity;

import com.example.Enums.PreviewStatus;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Preview {
    Long previewId;

    Project project;

    String url;
    String namespace;
    String podName;

    PreviewStatus status;

    Instant createdAt;
    Instant terminatedAt;


}
