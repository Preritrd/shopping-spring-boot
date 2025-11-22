// // package com.ecom.model;
// // import jakarta.persistence.Entity;
// // import jakarta.persistence.GeneratedValue;
// // import jakarta.persistence.GenerationType;
// // import jakarta.persistence.Id;
// // import jakarta.persistence.ManyToOne;
// // import jakarta.persistence.Transient;
// // import lombok.AllArgsConstructor;
// // import lombok.Getter;
// // import lombok.NoArgsConstructor;
// // import lombok.Setter;
// // @Entity
// // @AllArgsConstructor
// // @NoArgsConstructor
// // @Getter
// // @Setter
// // public class Cart {
// // 	@Id
// // 	@GeneratedValue(strategy = GenerationType.IDENTITY)
// // 	private Integer id;
// // 	@ManyToOne
// // 	private UserDtls user;
// // 	@ManyToOne
// // 	private Product product;
// // 	private Integer quantity;
// // 	@Transient
// // 	private Double totalPrice;
// // 	@Transient
// // 	private Double totalOrderPrice;
// //     public Double getTotalOrderPrice() {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// // }
// package com.ecom.model;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.Transient;
// import lombok.AllArgsConstructor;
// import lombok.Getter;
// import lombok.NoArgsConstructor;
// import lombok.Setter;
// @Entity
// @AllArgsConstructor
// @NoArgsConstructor
// @Getter
// @Setter
// public class Cart {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;
//     @ManyToOne
//     private UserDtls user;
//     @ManyToOne
//     private Product product;
//     private Integer quantity;
//     @Transient
//     private Double totalPrice;
//     @Transient
//     private Double totalOrderPrice;
//     // ✅ Calculate total price for this cart item
//     public Double getTotalPrice() {
//         if (product != null && product.getDiscountPrice() != null && quantity != null) {
//             return product.getDiscountPrice() * quantity;
//         }
//         return 0.0;
//     }
//     // ✅ Calculate total order price for this user's cart
//     public Double getTotalOrderPrice() {
//         // Since this represents a single Cart item, 
//         // usually totalOrderPrice is calculated in the service layer
//         // But if you want to keep it here:
//         return getTotalPrice();
//     }
// }
// package com.ecom.model;
// import java.time.LocalDateTime;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.Table;
// import jakarta.persistence.Transient;
// @Entity
// @Table(name = "cart")
// public class Cart {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;
//     @ManyToOne
//     private UserDtls user;
//     @ManyToOne
//     private Product product;
//     private Integer quantity;
//     @Transient
//     private Double totalPrice;
//     @Transient
//     private Double totalOrderPrice;
//     public Cart() {
//     }
//     public Cart(Integer id, UserDtls user, Product product, Integer quantity) {
//         this.id = id;
//         this.user = user;
//         this.product = product;
//         this.quantity = quantity;
//     }
//     public Integer getId() {
//         return id;
//     }
//     public void setId(Integer id) {
//         this.id = id;
//     }
//     public UserDtls getUser() {
//         return user;
//     }
//     public void setUser(UserDtls user) {
//         this.user = user;
//     }
//     public Product getProduct() {
//         return product;
//     }
//     public void setProduct(Product product) {
//         this.product = product;
//     }
//     public Integer getQuantity() {
//         return quantity;
//     }
//     public void setQuantity(Integer quantity) {
//         this.quantity = quantity;
//     }
//     public Double getTotalPrice() {
//         if (product != null && product.getDiscountPrice() != null && quantity != null) {
//             return product.getDiscountPrice() * quantity;
//         }
//         return 0.0;
//     }
//     public void setTotalPrice(Double totalPrice) {
//         this.totalPrice = totalPrice;
//     }
//     public Double getTotalOrderPrice() {
//         return getTotalPrice();
//     }
//     public void setTotalOrderPrice(Double totalOrderPrice) {
//         this.totalOrderPrice = totalOrderPrice;
//     }
//     public LocalDateTime getAddedAt() {
//         return null;
//     } // kept simple
//     public void setAddedAt(LocalDateTime t) {
//     }
// }
package com.ecom.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

/**
 * Cart entity (no Lombok). Contains explicit getters/setters required by
 * services.
 */
@Entity
@Table(name = "cart")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    private UserDtls user;

    @ManyToOne
    private Product product;

    private Integer quantity;

    @Transient
    private Double totalPrice;

    /**
     * totalOrderPrice is a transient field used to hold the running order total
     * when computing totals for a user's cart list. Service layer sets this.
     */
    @Transient
    private Double totalOrderPrice;

    @Transient
    private LocalDateTime addedAt;

    public Cart() {
    }

    public Cart(Integer id, UserDtls user, Product product, Integer quantity) {
        this.id = id;
        this.user = user;
        this.product = product;
        this.quantity = quantity;
    }

    // id
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // user
    public UserDtls getUser() {
        return user;
    }

    public void setUser(UserDtls user) {
        this.user = user;
    }

    // product
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    // quantity
    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    // totalPrice (computed per-cart-item)
    public Double getTotalPrice() {
        if (product != null) {
            Double price = product.getDiscountPrice() != null ? product.getDiscountPrice() : product.getPrice();
            if (price == null) {
                price = 0.0;
            }
            Integer q = quantity != null ? quantity : 0;
            return price * q;
        }
        return totalPrice != null ? totalPrice : 0.0;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    // totalOrderPrice (running total across cart items) - setter needed by service
    public Double getTotalOrderPrice() {
        return totalOrderPrice;
    }

    public void setTotalOrderPrice(Double totalOrderPrice) {
        this.totalOrderPrice = totalOrderPrice;
    }

    // addedAt
    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(LocalDateTime addedAt) {
        this.addedAt = addedAt;
    }
}
