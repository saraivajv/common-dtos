package com.imd.common.events;

import java.util.UUID;

public record ReserveEquipmentCommand(
        UUID sagaId,
        String name,
        Double salary
) implements SagaCommand {
}