package com.example.Entity;

import com.example.Enums.Duration;
import com.example.Enums.PlanType;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Data
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Plan {
    PlanType plan = PlanType.FREE;
    Duration duration;
    int max_projects;
    Long tokensLimit;
    Boolean unlimitedTokens = false;

}
