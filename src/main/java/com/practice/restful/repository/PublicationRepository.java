package com.practice.restful.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.practice.restful.entity.Publication;
import org.springframework.stereotype.Repository;

//public abstract class PublicationRepository implements JpaRepository<Publication, Long> {}

public interface  PublicationRepository extends JpaRepository<Publication, Long> {}