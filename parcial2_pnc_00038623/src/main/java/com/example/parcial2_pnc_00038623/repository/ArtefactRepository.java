package com.example.parcial2_pnc_00038623.repository;

import com.example.parcial2_pnc_00038623.entity.MagicArticle;
import com.example.parcial2_pnc_00038623.enums.MagicType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ArtefactRepository extends JpaRepository<MagicArticle, Long> {

    Optional<MagicArticle> findByNameIgnoreCase(String name);

    boolean existsByProviderId(Long providerId);

    @Query("SELECT a FROM MagicArticle a WHERE " +
            "(:type IS NULL OR a.type = :type) AND " +
            "(:maxPrice IS NULL OR a.price <= :maxPrice) AND " +
            "(:providerId IS NULL OR a.provider.id = :providerId)")
    List<MagicArticle> findWithFilters(
            @Param("type") MagicType type,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("providerId") Long providerId);
}