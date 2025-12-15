package com.imd.common.events;

import java.util.UUID;

public record EquipmentReservationResult(
        UUID sagaId,
        boolean success,
        String message
) implements SagaReply {
}