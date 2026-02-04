package com.examly.springapp.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.examly.springapp.model.*;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

        List<Task> findByEventId(Long eventId);

}
