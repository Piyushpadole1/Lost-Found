package com.piyush.service;

import com.piyush.entity.Claim;
import com.piyush.entity.ClaimStatus;

public interface ClaimService {

	public Claim findClaimById(Long id);
	public Claim createClaim(Claim claim);
	public Claim reviewClaim(Long id,ClaimStatus status);
	public void deleteClaim(Long id);
}
