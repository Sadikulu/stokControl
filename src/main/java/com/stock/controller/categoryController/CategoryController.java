package com.stock.controller.categoryController;

import com.stock.constants.Constants;
import com.stock.controller.categoryController.request.CategoryRequest;
import com.stock.controller.categoryController.request.CategoryUpdateRequest;
import com.stock.model.dto.CategoryDTO;
import com.stock.response.MessageResponse;
import com.stock.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/option")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<List<CategoryDTO>> getAllBrandsForOption(){
        return ResponseEntity.ok(categoryService.getAllCategoryList());
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<MessageResponse> saveCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
        CategoryDTO categoryDTO= categoryService.saveCategory(categoryRequest);
        MessageResponse response = new MessageResponse(Constants.CATEGORY_SUCCESSFULLY_SAVED, true,categoryDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<Page<CategoryDTO>> getAllCategoriesWithPage(@RequestParam(value = "q",required = false)String query,
                                                                      @RequestParam("page") int page,
                                                                      @RequestParam("size") int size, @RequestParam("sort") String prop,
                                                                      @RequestParam(value = "direction", required = false, defaultValue = "DESC") Direction direction) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction,prop));
        Page<CategoryDTO> pageDTO = categoryService.findAllWithPage(query,pageable);
        return ResponseEntity.ok(pageDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long id){
        CategoryDTO categoryDTO= categoryService.findCategoryById(id);
        return ResponseEntity.ok(categoryDTO);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<MessageResponse> updateCategory(@PathVariable Long id,
                                                      @Valid @RequestBody CategoryUpdateRequest categoryUpdateRequest){
        CategoryDTO categoryDTO=categoryService.updateCategory(id,categoryUpdateRequest);
        MessageResponse response = new MessageResponse(Constants.CATEGORY_SUCCESSFULLY_UPDATED, true,categoryDTO);
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<MessageResponse> deleteCategory(@PathVariable Long id){
        CategoryDTO categoryDTO=categoryService.removeById(id);
        MessageResponse response = new MessageResponse(Constants.CATEGORY_SUCCESSFULLY_DELETED, true,categoryDTO);
        return ResponseEntity.ok(response);
    }
}
