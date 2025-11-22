// // package com.ecom.model;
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
// // public class Category {
// // 	@Id
// // 	@GeneratedValue(strategy = GenerationType.IDENTITY)
// // 	private Integer id;
// // 	private String name;
// // 	private String imageName;
// // 	private Boolean isActive;
// //     public void setImageName(String imageName) {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// //     public String getName() {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// //     public String getImageName() {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// //     public void setName(String name) {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// //     public int getId() {
// //         throw new UnsupportedOperationException("Not supported yet.");
// //     }
// // }
// package com.ecom.model;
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
// public class Category {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;
//     private String name;
//     private String imageName;
//     private Boolean isActive = true;
//     // Optional: toString(), equals(), hashCode() for logging/debugging
//     @Override
//     public String toString() {
//         return "Category{" +
//                 "id=" + id +
//                 ", name='" + name + '\'' +
//                 ", imageName='" + imageName + '\'' +
//                 ", isActive=" + isActive +
//                 '}';
//     }
//     public Object getId() {
//         throw new UnsupportedOperationException("Not supported yet.");
//     }
// }
//model/Category.java file
// package com.ecom.model;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// @Entity
// public class Category {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;
//     private String name;
//     private String imageName;
//     private Boolean isActive = true;
//     public Category() {
//     }
//     public Category(Integer id, String name, String imageName, Boolean isActive) {
//         this.id = id;
//         this.name = name;
//         this.imageName = imageName;
//         this.isActive = isActive;
//     }
//     // Explicit getters and setters (controller expects these names)
//     public Integer getId() {
//         return id;
//     }
//     public void setId(Integer id) {
//         this.id = id;
//     }
//     // controller uses category.getName()
//     public String getName() {
//         return name;
//     }
//     public void setName(String name) {
//         this.name = name;
//     }
//     // controller uses setImageName(...) / getImageName()
//     public String getImageName() {
//         return imageName;
//     }
//     public void setImageName(String imageName) {
//         this.imageName = imageName;
//     }
//     // controller expects getIsActive() and setIsActive(...)
//     public Boolean getIsActive() {
//         return isActive;
//     }
//     public void setIsActive(Boolean isActive) {
//         this.isActive = isActive;
//     }
// }
package com.ecom.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String imageName;
    private Boolean isActive = true;

    public Category() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
