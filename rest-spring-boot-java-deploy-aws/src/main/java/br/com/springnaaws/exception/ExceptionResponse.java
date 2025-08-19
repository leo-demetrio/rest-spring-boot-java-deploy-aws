package br.com.springnaaws.exception;

import java.util.Date;

public record ExceptionResponse(Date timestamp, String message, String details) {
}
