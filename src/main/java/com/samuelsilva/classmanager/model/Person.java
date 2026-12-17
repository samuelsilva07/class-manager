package com.samuelsilva.classmanager.model;

import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Email;
import lombok.*;

@MappedSuperclass
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Person {
    @NonNull
    protected String fullName;
    @Email
    @NonNull
    protected String email;
}
