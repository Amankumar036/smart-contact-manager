package com.scm.formDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class userForm {

    @NotBlank(message = "Name is required")
    @Size(min=3,message = "Min 3 character is required")
    private String name;
    @Email(message = "Invalid Email")
    @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "password is required")
    private String password;
     @NotBlank(message = "About is required")
     @Size(min=4,message = "Min 3 character is required")
    private String about;
    @NotBlank(message = "Phone No. is required")
    @Size(min=10,message = "Min 10 No. required")
    private String contact;
    private String profilePic;
    

}
