package kh.edu.istad.stockms.dto;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
