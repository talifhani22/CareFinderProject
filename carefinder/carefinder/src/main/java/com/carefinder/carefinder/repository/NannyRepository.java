package com.carefinder.carefinder.repository;

import com.carefinder.carefinder.model.Nanny;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NannyRepository extends JpaRepository<Nanny, Long> {

    @Query(value = "SELECT * FROM nannies " +
            "WHERE (:city IS NULL OR city ILIKE CONCAT('%', :city, '%')) " +
            "AND (:province IS NULL OR province ILIKE CONCAT('%', :province, '%'))",
            nativeQuery = true)
    List<Nanny> searchByCity(@Param("city") String city,
                             @Param("province") String province);
}
