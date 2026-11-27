package org.greet.repository;

import org.greet.entity.Greet;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GreetJpaRepository extends JpaRepository<Greet, UUID> {
    @Query("SELECT g FROM Greet g  ORDER BY g.createdAt DESC")
    List<Greet> findGreetsWithLimit(Limit limit);
}
