package com.example.demo.publicuserexternalapi.repository;

import com.example.demo.publicuserexternalapi.entity.PublicUserExternalApiUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublicUserExternalApiUserRepository extends JpaRepository<PublicUserExternalApiUser, Long> {
}
