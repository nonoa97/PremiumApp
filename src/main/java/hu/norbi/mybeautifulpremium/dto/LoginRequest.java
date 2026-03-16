package hu.norbi.mybeautifulpremium.dto;

public record LoginRequest(
        String employeeCode,
        String password) {
}
