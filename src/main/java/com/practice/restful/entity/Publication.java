package com.practice.restful.entity;


import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "publication", schema = "bookstore")
public class Publication {
    @Id
    @Column(name="ID")
    Long id;

    @Column(name="NAME")
    String name;
}
