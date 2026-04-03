package com.doan.CCPawVerse.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ReviewDTO {
    private Long id;
    private String username;
    private Integer rating;
    private String comment;
    private String staffReply;
    private LocalDateTime replyDate;
    private LocalDateTime createdAt;
}
