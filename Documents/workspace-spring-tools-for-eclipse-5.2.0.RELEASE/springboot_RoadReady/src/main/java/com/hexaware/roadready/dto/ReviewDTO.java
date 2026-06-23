package com.hexaware.roadready.dto;

import java.time.LocalDate;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {

    private int rating;

    private String comments;

    private LocalDate reviewDate;

    private Long userId;

    private Long carId;
}