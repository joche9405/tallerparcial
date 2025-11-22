package com.tallerparcial.tallerparcial.dto;

public record LoginRequest(
    String correoElectronico,
    String contraseña
) {}