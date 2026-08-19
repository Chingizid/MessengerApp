package com.somename.messenger1.users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepo extends JpaRepository<Users, Integer>{
	Users findByUser(String user);
	Users findByPassword(String password);
	
	@Query("SELECT u.id FROM Users u WHERE u.user = :username")
    Integer findIdByUser(@Param("username") String username);
	
	@Query("SELECT u FROM Users u WHERE u.id = :id")
	Users findUserById(@Param("id") int id);
}
