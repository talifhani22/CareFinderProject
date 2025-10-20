package com.carefinder.carefinder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.carefinder.carefinder.model.Provider;
import java.util.List;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
    List<Provider> findBySuburbContainingIgnoreCaseOrAddressContainingIgnoreCaseOrNameContainingIgnoreCase(String suburb, String address, String name);
}
