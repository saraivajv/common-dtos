package com.imd.common.events;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.io.Serializable;
import java.util.UUID;

// 1. Diz ao Jackson para incluir o nome da classe como propriedade 'type'
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
// 2. Mapeia os nomes ('type') para as classes concretas
@JsonSubTypes({
        @JsonSubTypes.Type(value = SalaryValidationResult.class, name = "SalaryValidationResult"),
        @JsonSubTypes.Type(value = EquipmentReservationResult.class, name = "EquipmentReservationResult"),
        @JsonSubTypes.Type(value = DbCompletionResult.class, name = "DbCompletionResult")
})
public sealed interface SagaReply extends Serializable
        permits SalaryValidationResult, DbCompletionResult, EquipmentReservationResult {

    UUID sagaId();
}