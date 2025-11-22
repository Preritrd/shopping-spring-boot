// package com.ecom.repository;
// import java.util.List;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.data.jpa.repository.JpaRepository;
// import com.ecom.model.Product;
// public interface ProductRepository extends JpaRepository<Product, Integer> {
// 	List<Product> findByIsActiveTrue();
// 	Page<Product> findByIsActiveTrue(Pageable pageable);
// 	List<Product> findByCategory(String category);
// 	List<Product> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(String ch, String ch2);
// 	Page<Product> findByCategory(Pageable pageable, String category);
// 	Page<Product> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(String ch, String ch2,
// 			Pageable pageable);
// 	Page<Product> findByisActiveTrueAndTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(String ch, String ch2,
// 			Pageable pageable);
// }
package com.ecom.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ecom.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // active products
    List<Product> findByIsActiveTrue();

    Page<Product> findByIsActiveTrue(Pageable pageable);

    // find by category name (Category is an entity; compare its name)
    List<Product> findByCategory_Name(String category);

    // search by title OR category name
    List<Product> findByTitleContainingIgnoreCaseOrCategory_NameContainingIgnoreCase(String ch, String ch2);

    // pagination: category name first, then pageable
    Page<Product> findByCategory_Name(String category, Pageable pageable);

    Page<Product> findByTitleContainingIgnoreCaseOrCategory_NameContainingIgnoreCase(String ch, String ch2,
            Pageable pageable);

    // note: this translated predicate is (isActive = true AND title contains) OR category.name contains
    // Keep semantics same as original but use nested property name for category.
    Page<Product> findByIsActiveTrueAndTitleContainingIgnoreCaseOrCategory_NameContainingIgnoreCase(String ch,
            String ch2, Pageable pageable);
}
