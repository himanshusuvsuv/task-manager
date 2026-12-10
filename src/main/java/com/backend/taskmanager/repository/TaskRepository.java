package com.backend.taskmanager.repository;

import com.backend.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {}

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
