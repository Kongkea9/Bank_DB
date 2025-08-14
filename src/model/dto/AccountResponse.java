package model.dto;

public record AccountResponse(
        Integer id,
        String name,
        Double balance
) { }
