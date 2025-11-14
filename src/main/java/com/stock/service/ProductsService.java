package com.stock.service;

import com.stock.constants.Constants;
import com.stock.controller.productsController.request.ProductsRequest;
import com.stock.controller.productsController.request.ProductsUpdateRequest;
import com.stock.exception.BadRequestException;
import com.stock.exception.ResourceNotFoundException;
import com.stock.model.Products;
import com.stock.model.Role;
import com.stock.model.dto.ProductsDTO;
import com.stock.model.enums.RoleType;
import com.stock.repository.ProductsRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.apache.commons.math3.stat.descriptive.summary.Product;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductsService {

    //private final CategoryService categoryService;
    private final ProductsRepository productRepository;
    private final UserService userService;
    private final RoleService roleService;
    private final EntityManager entityManager;

    public Products findProductsById(Long id) {
        return productRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException(String.format(Constants.PRODUCTS_NOT_FOUND, id)));
    }

    public ProductsDTO getProductDTOById(Long id) {
        Products product = null;
        Role role = roleService.findByRoleName(RoleType.ROLE_ADMIN);
        boolean isAdmin = userService.getCurrentUser().getRoles().stream().anyMatch(r -> r.equals(role));
        if (isAdmin) {
            product = findProductsById(id);
        } else throw new ResourceNotFoundException(String.format(Constants.PRODUCTS_NOT_FOUND, id));
        return getProductsDTO(product);
    }

    private static @NotNull ProductsDTO getProductsDTO(Products product) {
        ProductsDTO productsDTO = new ProductsDTO();
        productsDTO.setBirim(product.getBirim());
        productsDTO.setMiktar(product.getMiktar());
        productsDTO.setUrunAdi(product.getUrunAdi());
        productsDTO.setBirimAlisFiyati(product.getBirimAlisFiyati());
        productsDTO.setBirimSatisFiyati(product.getBirimSatisFiyati());
        productsDTO.setUpdateDate(product.getUpdateDate());
        productsDTO.setCreateDate(product.getCreateDate());
        productsDTO.setBuiltin(product.getBuiltin());
        return productsDTO;
    }

    public ProductsDTO saveProduct(ProductsRequest productsRequest) {
        //Category category = categoryService.getCategoryById(productsRequest.getCategoryId());

        Products products = new Products();
        products.setUrunAdi(productsRequest.getUrunAdi());
        products.setBuiltin(productsRequest.getBuiltin());
        products.setBirimAlisFiyati(productsRequest.getBirimAlisFiyati());
        products.setBirimSatisFiyati(productsRequest.getBirimSatisFiyati());
        products.setMiktar(productsRequest.getMiktar());
        products.setBirim(productsRequest.getBirim());
        products.setStokAdedi(productsRequest.getStokAdedi());
        //product.setCategory(category);
        productRepository.save(products);

        return getProductsDTO(products);
    }

    public ProductsDTO updateProduct(Long id, ProductsUpdateRequest productsUpdateRequest) {
        Products products = findProductsById(id);
        //Category category = categoryService.getCategoryById(productUpdateRequest.getCategoryId());

        if (products.getBuiltin()) {
            throw new BadRequestException(Constants.NOT_PERMITTED_METHOD_MESSAGE);
        }

        products.setBirim(productsUpdateRequest.getBirim());
        products.setBirimAlisFiyati(productsUpdateRequest.getBirimAlisFiyati());
        products.setBirimSatisFiyati(productsUpdateRequest.getBirimSatisFiyati());
        products.setMiktar(productsUpdateRequest.getMiktar());
        products.setUrunAdi(productsUpdateRequest.getUrunAdi());
        products.setUpdateDate(LocalDateTime.now());
        //product.setCategory(category);

        productRepository.save(products);

        return getProductsDTO(products);
    }

    public ProductsDTO removeById(Long id) {
        Products products = findProductsById(id);
        if (products.getBuiltin()) {
            throw new BadRequestException(Constants.NOT_PERMITTED_METHOD_MESSAGE);
        }

        ProductsDTO productDTO = getProductsDTO(products);
        productRepository.deleteById(id);
        return productDTO;
    }

    public PageImpl<ProductsDTO> findAllWithQueryAndPage(String query, List<Long> categoryId, Pageable pageable) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Products> criteriaQuery = cb.createQuery(Products.class);
        Root<Products> root = criteriaQuery.from(Products.class);

        List<Predicate> predicates = new ArrayList<>();

        if (query != null && !query.isEmpty()) {
            String likeSearchText = "%" + query.toLowerCase(Locale.US) + "%";
            Predicate searchByTitle = cb.like(cb.lower(root.get("urunAdi")), likeSearchText);
            predicates.add(cb.or(searchByTitle));
        }

//        if (categoryId != null && !categoryId.isEmpty()) {
//            predicates.add(root.get("category").get("id").in(categoryId));
//        }

        Predicate finalPredicate = cb.and(predicates.toArray(new Predicate[0]));

        criteriaQuery.orderBy(pageable.getSort().stream()
                .map(order -> {
                    if (order.isAscending()) {
                        return cb.asc(root.get(order.getProperty()));
                    } else {
                        return cb.desc(root.get(order.getProperty()));
                    }
                })
                .collect(Collectors.toList()));

        criteriaQuery.where(finalPredicate);

        TypedQuery<Products> typedQuery = entityManager.createQuery(criteriaQuery);
        typedQuery.setFirstResult((int) pageable.getOffset());
        typedQuery.setMaxResults(pageable.getPageSize());

        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        countQuery.select(cb.count(countQuery.from(Product.class)));
        countQuery.where(finalPredicate);
        Long totalRecords = entityManager.createQuery(countQuery).getSingleResult();

        List<ProductsDTO> productDTOList = typedQuery.getResultList().stream()
                .map(product -> new ProductsDTO(product.getUrunAdi(), product.getMiktar(),
                        product.getBirim(), product.getBirimAlisFiyati(),
                        product.getBirimSatisFiyati(), product.getStokAdedi(),
                        product.getBuiltin(), product.getCreateDate(),
                        product.getUpdateDate()))
                .collect(Collectors.toList());

        return new PageImpl<>(productDTOList, pageable, totalRecords);
    }

    public Products findProductsByName(String name) {
        return productRepository.findByUrunAdi(name).orElseThrow(() ->
                new ResourceNotFoundException(String.format(Constants.PRODUCTS_NOT_FOUND, name)));
    }
}
