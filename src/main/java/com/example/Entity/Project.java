package com.example.Entity;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.List;
@Data
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Project {
    Long projectId; //Primary key
    Long id; //FK from User
    String projectName;
    String createdBy;
//    List<String> editors;
//    List<String> commentors;
    String projectUrl;
    Boolean is_public;
    Instant createdAt;
    Instant modifiedAt;
    Instant deletedAt;

}
