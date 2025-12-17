package com.example.RentalManagementApi.security;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ResponseToken {
    private String token;
}
