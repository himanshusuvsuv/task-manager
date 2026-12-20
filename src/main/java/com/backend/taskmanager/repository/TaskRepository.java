package com.backend.taskmanager.repository;

import com.backend.taskmanager.entity.Task;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // hibernate automatically write a query for this method from functional params
    Page<Task> findByCompleted(boolean completed, Pageable pageable);

    // hibernate translate JPQL into SQL
    @Query("SELECT t FROM Task t WHERE t.completed = true")
    List<Task> findCompletedTasks();

    // @Param("completed") -> this completed will be used inside the JPQL query.
    // Boolean completed -> the java method parameter name.
    @Query("""
    SELECT t FROM Task t
    WHERE (:completed IS NULL OR t.completed = :completed)
    AND (
        :keyword IS NULL
        OR LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
    )
    """)
    Page<Task> searchTasks(
            @Param("completed") Boolean completed,
            @Param("keyword") String keyword,
            Pageable pageable
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT t FROM Task t WHERE t.id = :id")
    Optional<Task> findByIdForUpdate(@Param("id") Long id);
}

///    No implementation required.
///
///    - Task → Entity this repository manages.
///    - Long → Data type of the entity's primary key (id).
///
///    By extending JpaRepository, Spring Data JPA automatically provides database operations.
///
///    Operations available out-of-the-box:
///
///    Method	          Purpose
///    ----------------------------------------------
///    save(task)	      Insert or update a task
///    findById(id)	  Find task by ID
///    findAll()	      Fetch all tasks
///    deleteById(id)	  Delete task
///    existsById(id)	  Check if task exists
///    count()	          Count all tasks
///
///    You don't write SQL for these basic operations.
