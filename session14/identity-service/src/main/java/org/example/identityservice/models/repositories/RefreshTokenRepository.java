package org.example.identityservice.models.repositories;

import org.example.identityservice.models.entities.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long> {
    Optional<RefreshToken> findByRefreshToken(String refreshToken);

    @Transactional
    @Modifying
    @Query("""
                update RefreshToken rf 
                SET rf.isRevoked = true
                    WHERE rf.user.id = :userId AND rf.isRevoked = false 
            """)
    void revokedRefreshTokenByUserId(@Param("userId") Long id);
}
