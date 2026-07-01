package dev.dafc.basic_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.dafc.basic_app.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
