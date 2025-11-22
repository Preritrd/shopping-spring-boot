// // package com.ecom.model;
// // import jakarta.persistence.Column;
// // import jakarta.persistence.Entity;
// // import jakarta.persistence.GeneratedValue;
// // import jakarta.persistence.GenerationType;
// // import jakarta.persistence.Id;
// // import lombok.AllArgsConstructor;
// // import lombok.Getter;
// // import lombok.NoArgsConstructor;
// // import lombok.Setter;
// // @AllArgsConstructor
// // @NoArgsConstructor
// // @Getter
// // @Setter
// // @Entity
// // public class Product {
// // 	@Id
// // 	@GeneratedValue(strategy = GenerationType.IDENTITY)
// // 	private Integer id;
// // 	@Column(length = 500)
// // 	private String title;
// // 	@Column(length = 5000)
// // 	private String description;
// // 	private String category;
// // 	private Double price;
// // 	private int stock;
// // 	private String image;
// // 	private int discount;
// // 	private Double discountPrice;
// // 	private Boolean isActive;
// //     public int getDiscount() {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// //     public void setImage(String imageName) {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// //     public void setDiscount(int i) {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// //     public void setDiscountPrice(double doubleValue) {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// // }
// package com.ecom.model;
// import jakarta.persistence.Column;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import lombok.AllArgsConstructor;
// import lombok.Getter;
// import lombok.NoArgsConstructor;
// import lombok.Setter;
// @AllArgsConstructor
// @NoArgsConstructor
// @Getter
// @Setter
// @Entity
// public class Product {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;
//     @Column(length = 500)
//     private String title;
//     @Column(length = 5000)
//     private String description;
//     private String category;
//     private Double price;
//     private int stock;
//     private String image;
//     private int discount;
//     private Double discountPrice;
//     private Boolean isActive = true;
//     // Optional: helper method to calculate discount price automatically
//     public void applyDiscount() {
//         if (price != null && discount > 0) {
//             this.discountPrice = price - (price * discount / 100);
//         } else {
//             this.discountPrice = price;
//         }
//     }
//     @Override
//     public String toString() {
//         return "Product{"
//                 + "id=" + id
//                 + ", title='" + title + '\''
//                 + ", description='" + description + '\''
//                 + ", category='" + category + '\''
//                 + ", price=" + price
//                 + ", stock=" + stock
//                 + ", image='" + image + '\''
//                 + ", discount=" + discount
//                 + ", discountPrice=" + discountPrice
//                 + ", isActive=" + isActive
//                 + '}';
//     }
// }
// package com.ecom.model;
// import jakarta.persistence.Column;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import lombok.AllArgsConstructor;
// import lombok.Getter;
// import lombok.NoArgsConstructor;
// import lombok.Setter;
// @AllArgsConstructor
// @NoArgsConstructor
// @Getter
// @Setter
// @Entity
// public class Product {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;
//     @Column(length = 500, nullable = false)
//     private String title;
//     @Column(length = 5000)
//     private String description;
//     private String category;
//     private Double price;
//     private int stock;
//     private String image;
//     private int discount;
//     private Double discountPrice;
//     private Boolean isActive = true;
//     // Helper method to calculate discounted price
//     public void applyDiscount() {
//         if (price != null && discount > 0) {
//             this.discountPrice = price - (price * discount / 100);
//         } else {
//             this.discountPrice = price;
//         }
//     }
//     @Override
//     public String toString() {
//         return "Product{"
//                 + "id=" + id
//                 + ", title='" + title + '\''
//                 + ", description='" + description + '\''
//                 + ", category='" + category + '\''
//                 + ", price=" + price
//                 + ", stock=" + stock
//                 + ", image='" + image + '\''
//                 + ", discount=" + discount
//                 + ", discountPrice=" + discountPrice
//                 + ", isActive=" + isActive
//                 + '}';
//     }
//     public Object getId() {
//         throw new UnsupportedOperationException("Not supported yet.");
//     }
// }
// //model/Product.java file
// package com.ecom.model;
// import jakarta.persistence.*;
// @Entity
// public class Product {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;
//     @Column(length = 500, nullable = false)
//     private String title;
//     @Column(length = 5000)
//     private String description;
//     @ManyToOne
//     private Category category;
//     private Double price;
//     private Integer stock;
//     private String image;
//     private Integer discount;
//     private Double discountPrice;
//     private Boolean isActive = true;
//     public Product() {
//     }
//     public Product(Integer id, String title, String description, Category category, Double price, Integer stock,
//             String image, Integer discount, Double discountPrice, Boolean isActive) {
//         this.id = id;
//         this.title = title;
//         this.description = description;
//         this.category = category;
//         this.price = price;
//         this.stock = stock;
//         this.image = image;
//         this.discount = discount;
//         this.discountPrice = discountPrice;
//         this.isActive = isActive;
//     }
//     // Explicit getters/setters to match controller usage
//     public Integer getId() {
//         return id;
//     }
//     public void setId(Integer id) {
//         this.id = id;
//     }
//     // title
//     public String getTitle() {
//         return title;
//     }
//     public void setTitle(String title) {
//         this.title = title;
//     }
//     // description
//     public String getDescription() {
//         return description;
//     }
//     public void setDescription(String description) {
//         this.description = description;
//     }
//     // category
//     public Category getCategory() {
//         return category;
//     }
//     public void setCategory(Category category) {
//         this.category = category;
//     }
//     // price (controller uses getPrice())
//     public Double getPrice() {
//         return price;
//     }
//     public void setPrice(Double price) {
//         this.price = price;
//     }
//     // stock
//     public Integer getStock() {
//         return stock;
//     }
//     public void setStock(Integer stock) {
//         this.stock = stock;
//     }
//     // image (controller uses setImage(...))
//     public String getImage() {
//         return image;
//     }
//     public void setImage(String image) {
//         this.image = image;
//     }
//     // discount (controller uses getDiscount())
//     public Integer getDiscount() {
//         return discount;
//     }
//     public void setDiscount(Integer discount) {
//         this.discount = discount;
//     }
//     // discountPrice (controller uses setDiscountPrice(...))
//     public Double getDiscountPrice() {
//         return discountPrice;
//     }
//     public void setDiscountPrice(Double discountPrice) {
//         this.discountPrice = discountPrice;
//     }
//     // isActive - controller doesn't rely on naming but provide getters/setters
//     public Boolean getIsActive() {
//         return isActive;
//     }
//     public void setIsActive(Boolean isActive) {
//         this.isActive = isActive;
//     }
//     // Helper that was present: compute discountPrice from price & discount
//     public void applyDiscount() {
//         if (price != null && discount != null && discount > 0) {
//             this.discountPrice = price - (price * discount / 100.0);
//         } else {
//             this.discountPrice = price;
//         }
//     }
// }
package com.ecom.model;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 500, nullable = false)
    private String title;

    @Column(length = 5000)
    private String description;

    @ManyToOne
    private Category category;

    private Double price;
    private Integer stock;
    private String image;
    private Integer discount;
    private Double discountPrice;
    private Boolean isActive = true;

    public Product() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public Double getDiscountPrice() {
        return discountPrice;
    }

    public void setDiscountPrice(Double discountPrice) {
        this.discountPrice = discountPrice;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public void applyDiscount() {
        if (price != null && discount != null && discount > 0) {
            this.discountPrice = price - (price * discount / 100.0);
        } else {
            this.discountPrice = price;
        }
    }
}
