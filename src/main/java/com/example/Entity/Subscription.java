package com.example.Entity;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Subscription {
    String subsctiptionId; //-------------primary key----------
    Long id; //------------------FK from User entity-------------
    String paymentId;//---------unq_key from payment portal---------
    Boolean is_Active;
    Boolean cancelled = false; //-------------default set to false when cancelled changes to true;
    Plan plan;


    LocalDateTime startDate;
    LocalDateTime endDate;




}
