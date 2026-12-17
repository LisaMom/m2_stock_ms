package kh.edu.istad.stockms.mapper;

import kh.edu.istad.stockms.dto.CategoryCreateRequest;
import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse mapCategoryToCategoryResponse(Category category);

    Category mapCategoryCreateRequestToCategory(CategoryCreateRequest categoryCreateRequest);

}
