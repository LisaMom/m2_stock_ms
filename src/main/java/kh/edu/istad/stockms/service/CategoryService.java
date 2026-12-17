package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.CategoryCreateRequest;
import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.dto.CategoryUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAll();

    Page<CategoryResponse> getAllWithPaging(int pageNumber, int pageSize);

    CategoryResponse getById(Integer id);

    List<CategoryResponse> filterByName(String name, String direction);

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    CategoryResponse updateById(Integer id, CategoryUpdateRequest categoryUpdateRequest);

    CategoryResponse updateIconById(Integer id, String icon);

    void deleteById(Integer id);

    boolean existsByName(String name);

}
