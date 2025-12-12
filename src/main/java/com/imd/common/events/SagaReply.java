package com.imd.common.events;
import java.io.Serializable;

// Sealed Interface para agrupar as respostas
public sealed interface SagaReply extends Serializable
        permits SalaryValidationResult, DbCompletionResult {}