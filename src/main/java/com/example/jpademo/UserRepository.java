package com.example.jpademo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// jpa repository require two parameter first is entity class and other one is primary key Datatype
// if we have 10 entity class then we have to 10 repository class

@Repository
public interface UserRepository extends JpaRepository<UserClassSpringBoot,Long> {
}
