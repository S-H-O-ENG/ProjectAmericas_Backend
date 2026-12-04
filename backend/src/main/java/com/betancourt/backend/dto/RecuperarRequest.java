// dto/RecuperarRequest.java
package com.betancourt.backend.dto;   // <-- ajusta al paquete real

import jakarta.validation.constraints.NotNull;

public record RecuperarRequest(@NotNull Integer cedula) {}
