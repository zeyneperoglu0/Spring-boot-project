package com.tpe.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @NotBlank
    @NotNull(message = "First name can't be null")
    @Size(min = 2, max = 25, message = "First name '${validated value}' must be between {min} and {max} chars")
    @Column(nullable = false, length = 25)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    private Integer grade;

    @Column(nullable = false, unique = true, length = 50)
    @Email(message = "Provide valid email")
    private String email;

    private String phoneNumber;

    @JsonFormat(shape = JsonFormat.Shape.STRING , pattern = "MM/dd/yyyy HH:mm:ss" , timezone = "Europe/Istanbul")
    private LocalDateTime createDate = LocalDateTime.now();

@OneToMany(mappedBy = "student")
    private List<Book> books = new ArrayList<>();















}
