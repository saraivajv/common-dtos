package com.imd.common.events;

import com.fasterxml.jackson.annotation.JsonTypeName;

import java.io.Serializable;
import java.util.UUID;

@JsonTypeName("DbCompletionResult")
public record DbCompletionResult(
        UUID sagaId,
        boolean success,
        String message,
        UUID dbId
) implements SagaReply, Serializable {
}