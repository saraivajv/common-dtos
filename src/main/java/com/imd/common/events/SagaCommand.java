package com.imd.common.events;
import java.io.Serializable;

// Sealed Interface para agrupar os comandos
public sealed interface SagaCommand extends Serializable
        permits ValidateSalaryCommand, CompleteCreationCommand {}