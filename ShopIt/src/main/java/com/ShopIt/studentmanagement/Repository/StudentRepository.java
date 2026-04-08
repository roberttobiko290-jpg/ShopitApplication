package com.ShopIt.studentmanagement.Repository;

import com.ShopIt.studentmanagement.Model.EntityStudent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  StudentRepository extends JpaRepository<EntityStudent, Long>
{

}
