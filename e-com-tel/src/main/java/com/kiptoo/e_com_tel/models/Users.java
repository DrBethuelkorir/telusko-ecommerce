    package com.kiptoo.e_com_tel.models;
    import jakarta.persistence.*;
    import lombok.Getter;
    import lombok.Setter;

    import java.util.ArrayList;
    import java.util.List;


    @Entity
    @Getter
    @Setter
    public class Users {

        @Id // You were missing this!
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String email;
        private String password;

        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
        private List<Products> products = new ArrayList<>();

        // This is the Many-to-Many relationship
        @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
        @JoinTable(
                name = "users_roles",
                joinColumns = @JoinColumn(name = "user_id"),
                inverseJoinColumns = @JoinColumn(name = "role_id")
        )
        private List<Roles> roles = new ArrayList<>();
    }