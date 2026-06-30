package com.myproject.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 100)
    private String username;

    @Column(length = 200, nullable = false, unique = true)
    @NonNull
    private String email;

    @Column(length = 200, name = "full_name", nullable = false)
    @NonNull
    private String fullName;

    @Column(length = 20)
    @NonNull
    private String provider;

    @OneToMany(mappedBy = "user")
    private List<Task> tasks;
}
