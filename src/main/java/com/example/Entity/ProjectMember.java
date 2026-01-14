package com.example.Entity;

import com.example.Enums.Role;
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
public class ProjectMember {
    Long projectMemberId;

    Long invitedBy;//----------foreign key from user table------------

    Long projectId;//---------foreign Key from projects table----------

    Role role = Role.VIEW_ONLY;// ----------default set to viewonly--------

    Instant invitedAt;
}
