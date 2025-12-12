package com.imd.common.events;
import java.io.Serializable;
import java.util.UUID;

public record ValidateSalaryCommand(UUID sagaId, String name, String position, Double salary) implements Serializable, SagaCommand {}