package com.imd.common.events;
import java.io.Serializable;
import java.util.UUID;

public record DbCompletionResult(UUID sagaId, UUID dbId, boolean success) implements Serializable, SagaReply {}