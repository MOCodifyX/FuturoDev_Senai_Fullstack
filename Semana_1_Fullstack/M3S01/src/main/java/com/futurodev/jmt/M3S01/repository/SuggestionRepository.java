package com.futurodev.jmt.M3S01.repository;

import com.futurodev.jmt.M3S01.entity.SuggestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SuggestionRepository extends JpaRepository<SuggestionEntity, Long> {

    List<SuggestionEntity> findByTitleContainingIgnoreCaseOrderByUpdatedAtDesc(String title);

    List<SuggestionEntity> findAllByOrderByUpdatedAtDesc();
}

