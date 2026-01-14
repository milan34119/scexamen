package com.team13.softwarecraftmanship.domain.events;

public record DomainResult<T>(
        T entity,
        Object event
) {}
