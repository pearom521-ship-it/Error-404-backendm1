package kh.edu.istad.restfulapi.service;

import kh.edu.istad.restfulapi.dto.CategoryCreateRequest;
import kh.edu.istad.restfulapi.dto.CategoryResponse;

import java.util.List;
import java.util.UUID;

public interface CategoryService {

    void deleteById(UUID id);

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    List<CategoryResponse> getAll();

    CategoryResponse getById(UUID id);
}