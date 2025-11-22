// package com.ecom.model;
// import java.util.Date;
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
// public class UserDtls {
// 	@Id
// 	@GeneratedValue(strategy = GenerationType.IDENTITY)
// 	private Integer id;
// 	private String name;
// 	private String mobileNumber;
// 	private String email;
// 	private String address;
// 	private String city;
// 	private String state;
// 	private String pincode;
// 	private String password;
// 	private String profileImage;
// 	private String role;
// 	private Boolean isEnable;
// 	private Boolean accountNonLocked;
// 	private Integer failedAttempt;
// 	private Date lockTime;
// 	private String resetToken;
//     public void setProfileImage(String imageName) {
//         throw new UnsupportedOperationException("Not supported yet.");
//     }
//     public void setPassword(String encodePassword) {
//         throw new UnsupportedOperationException("Not supported yet.");
//     }
//     public Integer getId() {
//         throw new UnsupportedOperationException("Not supported yet.");
//     }
//     public String getPassword() {
//         throw new UnsupportedOperationException("Not supported yet.");
//     }
// }
// package com.ecom.model;
// import java.util.Date;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// @Entity
// public class UserDtls {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;
//     private String name;
//     private String mobileNumber;
//     private String email;
//     private String address;
//     private String city;
//     private String state;
//     private String pincode;
//     private String password;
//     private String profileImage;
//     private String role = "ROLE_USER";
//     private Boolean isEnable = true;
//     private Boolean accountNonLocked = true;
//     private Integer failedAttempt = 0;
//     private Date lockTime;
//     private String resetToken;
//     public UserDtls() {
//     }
//     // All-args constructor if you need it
//     public UserDtls(Integer id, String name, String mobileNumber, String email, String address, String city,
//             String state, String pincode, String password, String profileImage, String role, Boolean isEnable,
//             Boolean accountNonLocked, Integer failedAttempt, Date lockTime, String resetToken) {
//         this.id = id;
//         this.name = name;
//         this.mobileNumber = mobileNumber;
//         this.email = email;
//         this.address = address;
//         this.city = city;
//         this.state = state;
//         this.pincode = pincode;
//         this.password = password;
//         this.profileImage = profileImage;
//         this.role = role;
//         this.isEnable = isEnable;
//         this.accountNonLocked = accountNonLocked;
//         this.failedAttempt = failedAttempt;
//         this.lockTime = lockTime;
//         this.resetToken = resetToken;
//     }
//     // Explicit getters and setters used by controller
//     public Integer getId() {
//         return id;
//     }
//     public void setId(Integer id) {
//         this.id = id;
//     }
//     // name
//     public String getName() {
//         return name;
//     }
//     public void setName(String name) {
//         this.name = name;
//     }
//     // mobileNumber
//     public String getMobileNumber() {
//         return mobileNumber;
//     }
//     public void setMobileNumber(String mobileNumber) {
//         this.mobileNumber = mobileNumber;
//     }
//     // email (controller uses getEmail())
//     public String getEmail() {
//         return email;
//     }
//     public void setEmail(String email) {
//         this.email = email;
//     }
//     // address
//     public String getAddress() {
//         return address;
//     }
//     public void setAddress(String address) {
//         this.address = address;
//     }
//     // city
//     public String getCity() {
//         return city;
//     }
//     public void setCity(String city) {
//         this.city = city;
//     }
//     // state
//     public String getState() {
//         return state;
//     }
//     public void setState(String state) {
//         this.state = state;
//     }
//     // pincode
//     public String getPincode() {
//         return pincode;
//     }
//     public void setPincode(String pincode) {
//         this.pincode = pincode;
//     }
//     // password (controller uses setPassword(...) and passwordEncoder.matches uses getPassword())
//     public String getPassword() {
//         return password;
//     }
//     public void setPassword(String password) {
//         this.password = password;
//     }
//     // profileImage (controller uses setProfileImage(...))
//     public String getProfileImage() {
//         return profileImage;
//     }
//     public void setProfileImage(String profileImage) {
//         this.profileImage = profileImage;
//     }
//     // role
//     public String getRole() {
//         return role;
//     }
//     public void setRole(String role) {
//         this.role = role;
//     }
//     // isEnable
//     public Boolean getIsEnable() {
//         return isEnable;
//     }
//     public void setIsEnable(Boolean isEnable) {
//         this.isEnable = isEnable;
//     }
//     // accountNonLocked
//     public Boolean getAccountNonLocked() {
//         return accountNonLocked;
//     }
//     public void setAccountNonLocked(Boolean accountNonLocked) {
//         this.accountNonLocked = accountNonLocked;
//     }
//     // failedAttempt
//     public Integer getFailedAttempt() {
//         return failedAttempt;
//     }
//     public void setFailedAttempt(Integer failedAttempt) {
//         this.failedAttempt = failedAttempt;
//     }
//     // lockTime
//     public Date getLockTime() {
//         return lockTime;
//     }
//     public void setLockTime(Date lockTime) {
//         this.lockTime = lockTime;
//     }
//     // resetToken
//     public String getResetToken() {
//         return resetToken;
//     }
//     public void setResetToken(String resetToken) {
//         this.resetToken = resetToken;
//     }
// }
package com.ecom.model;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UserDtls {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String mobileNumber;
    private String email;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String password;
    private String profileImage;
    private String role = "ROLE_USER";
    private Boolean isEnable = true;
    private Boolean accountNonLocked = true;
    private Integer failedAttempt = 0;
    private Date lockTime;
    private String resetToken;

    public UserDtls() {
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

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Boolean getIsEnable() {
        return isEnable;
    }

    public void setIsEnable(Boolean isEnable) {
        this.isEnable = isEnable;
    }

    public Boolean getAccountNonLocked() {
        return accountNonLocked;
    }

    public void setAccountNonLocked(Boolean accountNonLocked) {
        this.accountNonLocked = accountNonLocked;
    }

    public Integer getFailedAttempt() {
        return failedAttempt;
    }

    public void setFailedAttempt(Integer failedAttempt) {
        this.failedAttempt = failedAttempt;
    }

    public Date getLockTime() {
        return lockTime;
    }

    public void setLockTime(Date lockTime) {
        this.lockTime = lockTime;
    }

    public String getResetToken() {
        return resetToken;
    }

    public void setResetToken(String resetToken) {
        this.resetToken = resetToken;
    }
}
