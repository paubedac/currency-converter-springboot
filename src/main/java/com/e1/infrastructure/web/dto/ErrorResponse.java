package com.e1.infrastructure.web.dto;

import java.time.LocalDateTime;

public record ErrorResponse(int code, String message, LocalDateTime timestamp) {
  
}
