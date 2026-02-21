package com.athul.projects.lovable_clone.entity;

import com.athul.projects.lovable_clone.enums.SubscriptionStatus;

import java.time.Instant;

public class Subscription {

    Long id;

    User user;
    Plan plan;
    // these above 2 fields will automatically get converted to
    // user_id and plan_id in the database when we use an ORM like Hibernate or JPA

    SubscriptionStatus status;

    String stripeCustomerId;
    String stripeSubscriptionId;

    Instant currentPeriodStart;
    Instant currentPeriodEnd;
    Boolean cancelAtPeriodEnd = false;

    Instant createdAt;
    Instant updatedAt;
}
