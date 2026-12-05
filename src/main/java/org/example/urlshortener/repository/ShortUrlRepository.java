package org.example.urlshortener.repository;

import org.example.urlshortener.entity.ShortUrl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
@Repository
public interface ShortUrlRepository extends JpaRepository<ShortUrl,Long>
{

    Optional<ShortUrl> findByShortCode(String shortCode);
    boolean existsByShortCode(String shortCode);
    void deleteByExpiresAtBefore(LocalDateTime now);


    Page<ShortUrl> findByExpiresAtBefore(LocalDateTime now, Pageable pageable);
    @Modifying
    @Query(
            """
     update ShortUrl s
     set s.clickCount=s.clickCount+1
     where s.shortCode=:code
      """
    )
    int incrementClickCount(@Param("code") String code);
}
