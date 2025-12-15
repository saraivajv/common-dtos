package com.imd.common.events;

import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.UUID;

@JsonTypeName("CompensateStockCommand")
public record CompensateStockCommand(
        UUID sagaId,
        String reason
) implements SagaCommand {
}