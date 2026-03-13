package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.entity.Service;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ServiceRepository extends JpaRepository<Service,Integer>
{

    @Transactional
    @Modifying
    @Query("update Service s set s.name=:name, s.status=:status where s.id=:id")
    int updateService(@Param("id") int id,
                      @Param("name") String name,
                      @Param("status") String status);
}