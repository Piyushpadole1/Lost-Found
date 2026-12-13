package com.piyush.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.piyush.entity.Claim;
import com.piyush.entity.ClaimStatus;
import com.piyush.entity.ItemStatus;
import com.piyush.exception.ClaimAlreadyReviewedException;
import com.piyush.exception.ClaimNotFoundException;
import com.piyush.exception.InvalidClaimStatusException;
import com.piyush.repository.ClaimRepository;

@Service
public class ClaimServiceImpl implements ClaimService {

	final private ClaimRepository claimRepo;
	public ClaimServiceImpl(ClaimRepository claimrepo) {
		this.claimRepo=claimrepo;
	}
	@Override
	public Claim findClaimById(Long id) {
		Claim claim=claimRepo.findById(id).orElseThrow(()->new ClaimNotFoundException("Claim Not Found"));
		return claim;
	}

	@Override
	public Claim createClaim(Claim claim) {
		return claimRepo.save(claim);
	}

	@Override
	@Transactional
	public Claim reviewClaim(Long id, ClaimStatus status) {
		Claim claim=claimRepo.findById(id).orElseThrow(()->new ClaimNotFoundException("Claim Not Found"));
		if(status==ClaimStatus.PENDING ) {
			throw new InvalidClaimStatusException("Fuck You Samiksha");
		}
		if(claim.getReviewedAt()!=null) {
			throw new ClaimAlreadyReviewedException("The Claim Has Been Already Reviewed");
		}
			claim.setStatus(status);
			claim.setReviewedAt(LocalDateTime.now());
			if(status==ClaimStatus.APPROVED) {
				claim.getItem().setStatus(ItemStatus.CLAIMED);
			}
		
		return claimRepo.save(claim);
	}

	@Override
	public void deleteClaim(Long id) {

		Claim claim=claimRepo.findById(id).orElseThrow(()->new ClaimNotFoundException("Claim Not Found"));
		claimRepo.delete(claim);
		//claimRepo.deleteById(id);
	}

}
