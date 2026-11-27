package kh.edu.istad.restfulapi.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Builder
@Getter
public class CategoryResponse {
     UUID id;
     String name;
     String icon;
}