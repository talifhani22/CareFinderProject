package com.carefinder.carefinder.repository;

import com.carefinder.carefinder.model.Creche;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CrecheRepository extends JpaRepository<Creche, Long> {

    @Query(value = "SELECT * FROM creches " +
            "WHERE (:city IS NULL OR city ILIKE CONCAT('%', :city, '%')) " +
            "AND (:province IS NULL OR province ILIKE CONCAT('%', :province, '%')) " +
            "AND (:category IS NULL OR category ILIKE CONCAT('%', :category, '%'))",
            nativeQuery = true)
    List<Creche> search(@Param("city") String city,
                        @Param("province") String province,
                        @Param("category") String category);
}
