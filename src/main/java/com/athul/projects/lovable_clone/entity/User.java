package com.athul.projects.lovable_clone.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE) // now no need to separately write private for each field, it will be applied to all fields in the class
public class User {
//    private Long id;
    Long id;

    String email;
    String passwordHash;
    String name;

    String avatarUrl;

    Instant createdAt; // this we can use instead of LocalDateTime because it is timezone agnostic and can be easily converted to any timezone on the client side
    Instant updatedAt;
    Instant deletedAt; //soft delete, if this field is not null then the user is considered deleted, but we keep the record in the database for historical purposes and to maintain data integrity with other tables like Subscription
}
