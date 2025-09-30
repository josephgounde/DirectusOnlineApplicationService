package com.example.DirectusFormExtend.dto;




import lombok.Data;
import java.util.List;

@Data
public class DirectusResponseDto {
    private List<FormDataResponseDto> data;
}