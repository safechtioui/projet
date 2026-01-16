package com.siga.internshipflow.repository;

import com.siga.internshipflow.model.Stage;
import com.siga.internshipflow.model.Stage.StatutStage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StageRepository extends JpaRepository<Stage, Long> {
    List<Stage> findByStatut(StatutStage statut);
}





