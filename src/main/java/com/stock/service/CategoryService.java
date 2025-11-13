package com.stock.service;

import com.stock.constants.Constants;
import com.stock.controller.categoryController.request.CategoryRequest;
import com.stock.controller.categoryController.request.CategoryUpdateRequest;
import com.stock.exception.BadRequestException;
import com.stock.exception.ConflictException;
import com.stock.exception.ResourceNotFoundException;
import com.stock.model.Category;
import com.stock.model.Role;
import com.stock.model.dto.CategoryDTO;
import com.stock.model.dto.ProductsDTO;
import com.stock.model.enums.RoleType;
import com.stock.repository.CategoryRepository;
import com.stock.repository.ProductsRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final RoleService roleService;
    private final EntityManager entityManager;
    private final UserService userService;
    private final ProductsRepository productRepository;

    public CategoryDTO saveCategory(CategoryRequest categoryRequest) {
        Category category = new Category();

        boolean existTitle = categoryRepository.existsByTitle(categoryRequest.getTitle());
        if (existTitle) {
            throw new ConflictException(String.format(Constants.CATEGORY_USED_EXCEPTION, categoryRequest.getTitle()));
        }
        category.setTitle(categoryRequest.getTitle());

        categoryRepository.save(category);
        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setId(category.getId());
        categoryDTO.setTitle(category.getTitle());
        categoryDTO.setBuiltIn(category.getBuiltIn());
        categoryDTO.setUpdateAt(category.getUpdateAt());
        categoryDTO.setCreateAt(category.getCreateAt());
        return categoryDTO;
    }

    public Page<CategoryDTO> findAllWithPage(String query, Pageable pageable) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Category> criteriaQuery = cb.createQuery(Category.class);
        Root<Category> root = criteriaQuery.from(Category.class);

        List<Predicate> predicates = new ArrayList<>();
        Predicate finalPredicate = null;

        if (query != null && !query.isEmpty()) {
            String likeSearchText = "%" + query.toLowerCase(Locale.US) + "%";
            System.err.println(likeSearchText);
            predicates.add(cb.like(cb.lower(root.get("title")), likeSearchText));
        }

        finalPredicate = cb.and(predicates.toArray(new Predicate[0]));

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

        TypedQuery<Category> typedQuery = entityManager.createQuery(criteriaQuery);
        typedQuery.setFirstResult((int) pageable.getOffset());
        typedQuery.setMaxResults(pageable.getPageSize());

        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        countQuery.select(cb.count(countQuery.from(Category.class)));
        countQuery.where(finalPredicate);
        Long totalRecords = entityManager.createQuery(countQuery).getSingleResult();

        List<CategoryDTO> categoryDTOS = typedQuery.getResultList().stream()
                .map(category -> new CategoryDTO(category.getId(), category.getTitle(),
                        category.getBuiltIn(), category.getCreateAt(),
                        category.getUpdateAt()))
                .collect(Collectors.toList());

        return new PageImpl<>(categoryDTOS, pageable, totalRecords);
    }

    public CategoryDTO findCategoryById(Long id) {
        Category category = null;
        try {
            Role role = roleService.findByRoleName(RoleType.ROLE_ADMIN);
            boolean isAdmin = userService.getCurrentUser().getRoles().stream().anyMatch(r -> r.equals(role));
            if (isAdmin) {
                category = categoryRepository.findById(id).orElseThrow(() ->
                        new ResourceNotFoundException(Constants.CATEGORY_NOT_FOUND));
            } else {
                throw new ResourceNotFoundException(Constants.CATEGORY_NOT_FOUND);
            }
        } catch (ResourceNotFoundException e) {

            category = categoryRepository.getCategoryByStatus_PublishedAndId(id).orElseThrow(() ->
                    new ResourceNotFoundException(Constants.CATEGORY_NOT_FOUND));
        }

        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setId(category.getId());
        categoryDTO.setTitle(category.getTitle());
        categoryDTO.setBuiltIn(category.getBuiltIn());
        categoryDTO.setUpdateAt(category.getUpdateAt());
        categoryDTO.setCreateAt(category.getCreateAt());
        return categoryDTO;
    }

    public CategoryDTO updateCategory(Long id, CategoryUpdateRequest categoryUpdateRequest) {
        Category category = getCategoryById(id);
        if (category.getBuiltIn()) {
            throw new BadRequestException(Constants.NOT_PERMITTED_METHOD_MESSAGE);
        }
        boolean existsTitle = categoryRepository.existsByTitle(categoryUpdateRequest.getTitle());

        if (existsTitle && !categoryUpdateRequest.getTitle().equalsIgnoreCase(category.getTitle())) {
            throw new ConflictException(String.format(Constants.CATEGORY_USED_EXCEPTION, categoryUpdateRequest.getTitle()));
        }

        category.setTitle(categoryUpdateRequest.getTitle());
        category.setUpdateAt(LocalDateTime.now());
        categoryRepository.save(category);

        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setId(category.getId());
        categoryDTO.setTitle(category.getTitle());
        categoryDTO.setBuiltIn(category.getBuiltIn());
        categoryDTO.setUpdateAt(category.getUpdateAt());
        categoryDTO.setCreateAt(category.getCreateAt());
        return categoryDTO;
    }

    public CategoryDTO removeById(Long id) {
        Category category = getCategoryById(id);
        if (category.getBuiltIn()) {
            throw new BadRequestException(Constants.NOT_PERMITTED_METHOD_MESSAGE);
        }
        Boolean existsProduct = productRepository.existsByCategoryId(id);

        if (existsProduct) {
            throw new BadRequestException(Constants.NOT_PERMITTED_METHOD_MESSAGE);
        }

        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setId(category.getId());
        categoryDTO.setTitle(category.getTitle());
        categoryDTO.setBuiltIn(category.getBuiltIn());
        categoryDTO.setUpdateAt(category.getUpdateAt());
        categoryDTO.setCreateAt(category.getCreateAt());

        categoryRepository.delete(category);
        return categoryDTO;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(String.format(Constants.CATEGORY_NOT_FOUND, id)));
    }

    public List<CategoryDTO> getAllCategoryList() {
        List<Category> categoryList = categoryRepository.findAll();
        return categoryList.stream()
                .map(category -> new CategoryDTO(category.getId(), category.getTitle(),
                        category.getBuiltIn(), category.getCreateAt(),
                        category.getUpdateAt()))
                .collect(Collectors.toList());
    }

    public void removeAllBuiltInFalseCategories() {
        categoryRepository.deleteAllByBuiltInFalse();
    }

    public long countCategoryRecords() {
        return categoryRepository.count();
    }
}
