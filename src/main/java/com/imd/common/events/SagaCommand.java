package com.imd.common.events;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.io.Serializable;
import java.util.UUID;

// 1. Diga ao Jackson para incluir o nome da classe como propriedade 'type'
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ValidateSalaryCommand.class, name = "ValidateSalaryCommand"),
        @JsonSubTypes.Type(value = ReserveEquipmentCommand.class, name = "ReserveEquipmentCommand"),
        @JsonSubTypes.Type(value = CompleteCreationCommand.class, name = "CompleteCreationCommand"),
        @JsonSubTypes.Type(value = CompensateStockCommand.class, name = "CompensateStockCommand")
})
public sealed interface SagaCommand extends Serializable
        permits CompensateStockCommand, CompleteCreationCommand, ReserveEquipmentCommand, ValidateSalaryCommand {
    UUID sagaId();
}