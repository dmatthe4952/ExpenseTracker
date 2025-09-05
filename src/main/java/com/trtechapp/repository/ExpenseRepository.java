package com.trtechapp.repository;

import com.trtechapp.model.Expense;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {

    Optional<Expense> findByIdAndUserId(int id, Long userId);

    List<Expense>  findByUserIdOrderByDateDesc(Long userId);
}
