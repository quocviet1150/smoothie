package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.RoleUrls;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleUrlsRepository extends JpaRepository<RoleUrls, Long> {

    List<RoleUrls> findByRole_RoleId(Long roleId);

    List<RoleUrls> findByRole_RoleIdAndActiveTrue(Long roleId);

    Optional<RoleUrls> findByRole_RoleIdAndUrlPatternAndHttpMethod(
            Long roleId,
            String urlPattern,
            String httpMethod
    );

    boolean existsByRole_RoleIdAndUrlPatternAndHttpMethod(
            Long roleId,
            String urlPattern,
            String httpMethod
    );
}