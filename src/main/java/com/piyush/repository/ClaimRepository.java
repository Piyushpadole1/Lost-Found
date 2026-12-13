package com.piyush.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.piyush.entity.Claim;
import com.piyush.entity.Item;
import com.piyush.entity.Student;

public interface ClaimRepository extends JpaRepository<Claim, Long> {

	public List<Claim>findByClaimant(Student claimant);
	public List<Claim>findByItem(Item item);
}
