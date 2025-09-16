package com.springbootwebtutorial.springbootwebtutorial.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springbootwebtutorial.springbootwebtutorial.entities.EmployeeEntity;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long>{
    
    // mujhe apne bhi banaaye hue methods define krne ki need nhi hai,
    // JPA Repository will automatically define this method
    List<EmployeeEntity> findByName(String name);
}
