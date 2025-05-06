package com.Manager.manager.Repository;

import com.Manager.manager.Entity.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserData,Long> {
    UserData findByUsername(String name);
}
