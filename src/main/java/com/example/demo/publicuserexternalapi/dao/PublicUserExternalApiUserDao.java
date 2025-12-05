package com.example.demo.publicuserexternalapi.dao;

import com.example.demo.publicuserexternalapi.entity.PublicUserExternalApiUser;
import com.example.demo.publicuserexternalapi.repository.PublicUserExternalApiUserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PublicUserExternalApiUserDao {

    private final PublicUserExternalApiUserRepository repository;

    public PublicUserExternalApiUserDao(PublicUserExternalApiUserRepository repository) {
        this.repository = repository;
    }

    public Optional<PublicUserExternalApiUser> findById(Long id) {
        return repository.findById(id);
    }

    public PublicUserExternalApiUser save(PublicUserExternalApiUser user) {
        return repository.save(user);
    }
}
