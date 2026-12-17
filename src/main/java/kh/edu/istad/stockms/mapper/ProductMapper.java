package kh.edu.istad.stockms.mapper;

import kh.edu.istad.stockms.dto.ProductCreateRequest;
import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductResponse mapProductToProductResponse(Product product);

    @Mapping(target = "category", ignore = true)
    Product mapProductCreateRequestToProduct(ProductCreateRequest productCreateRequest);

}
