package com.piyush.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Entity
@Table(name="Claims")
@Setter
@Getter
public class Claim {
	@Id
	@Column(name="Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="Message",nullable = false)
	private String message;
	
	@Column(name="Claim_Status")
	@Enumerated(EnumType.STRING)
	private ClaimStatus status=ClaimStatus.PENDING;
	
	@Column(name="Created_At")
	private LocalDateTime createdAt;
	
	@Column(name="Reviewed_At",nullable = true )
	private LocalDateTime reviewedAt;
	
	@ManyToOne
	@JoinColumn(name="claimed_by_id", nullable = false)
	private Student claimant;
	
	@ManyToOne
	@JoinColumn(name="item_id",nullable = false)
	private Item item;
	
	@PrePersist
	public void setCreatedAt() {
		this.createdAt=LocalDateTime.now();
	}
	
	
}
