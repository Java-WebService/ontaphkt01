package com.example.hkt.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookDTO {
    private Long id;

    @NotBlank(message = "Khong duoc de trong title")
    private String title;

    @NotBlank(message = "Khong duoc de trong author")
    private String author;

    @NotBlank(message = "Khong duoc de trong price")
    @Min(value = 1000, message = "Gia nho nhat la 1000")
    private Double price;

    @NotBlank(message = "Khong duoc de trong pushlishedYear")
    @Min(value = 1900, message = "Nam san xuat phai ttu 1900 tro di")
    private Integer publishedYear;
}
