package com.imd.common.events;
import java.io.Serializable;
import java.util.UUID;

public record SalaryValidationResult(UUID sagaId, boolean approved, String reason) implements Serializable, SagaReply {}