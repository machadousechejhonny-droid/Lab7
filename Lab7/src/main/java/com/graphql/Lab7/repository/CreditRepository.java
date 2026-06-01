package com.graphql.Lab7.repository;

import com.graphql.Lab7.entity.Credit;
import com.graphql.Lab7.entity.CreditCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreditRepository extends JpaRepository<Credit, Long> {

	List<Credit> findByCategory(CreditCategory category);
}
