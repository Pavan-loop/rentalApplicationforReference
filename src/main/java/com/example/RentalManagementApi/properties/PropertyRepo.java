package com.example.RentalManagementApi.properties;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PropertyRepo extends JpaRepository<Property, Long> {
    Optional<Property> findById(long id);
    List<Property> findPropertyByUserId(Long id);
    Optional<Property> findByIdAndUserId(Long propertyId, Long userId);
    @Transactional
    int deleteByIdAndUserId(Long propertyId, Long userId);

    @Query(
            value = "SELECT COUNT(*) FROM property right join _user on property.user_id=_user.id where _user.email=:email",
            nativeQuery = true
    )
    long countByEmail(@Param("email") String email);

    @Query("SELECT p FROM Property p WHERE p.user.email = :email and p.id = :id")
    Optional<Property> getPropertyByEmail(@Param("email") String email, @Param("id") Long id);
}
