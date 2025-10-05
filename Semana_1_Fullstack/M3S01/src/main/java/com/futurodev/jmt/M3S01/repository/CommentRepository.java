package com.futurodev.jmt.M3S01.repository;

import com.futurodev.jmt.M3S01.entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<CommentEntity, Long> {
    List<CommentEntity> findBySuggestionIdOrderBySentAtDesc(Long suggestionId);
}


