package com.rohan.project.Model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Data
@Builder
public class Company {
    private String name;
    private String address;
    private String phoneNumber;
    private String email;

}
