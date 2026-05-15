package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto;

public record ApiResponse<T>(T data, String message, int status) {}