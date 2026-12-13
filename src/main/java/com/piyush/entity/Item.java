package com.piyush.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="Items")
public class Item {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="ID")
	private Long id;
	
	@Column(name="Title",nullable = false)
	private String title;
	
	@Column(name="Description",nullable=false)
	private String description;
	
	@Column(name="Item_Category",nullable = false)
	@Enumerated(EnumType.STRING)
	private ItemCategory category;
	
	@Column(name="Item_Type",nullable = false)
	@Enumerated(EnumType.STRING)
	private ItemType type;
	
	@Column(name = "Location",nullable = false)
	private String location;
	
	@Column(name="Event_Date",nullable = false)
	private LocalDate eventDate;
	
	@Column(name="Item_Status",nullable = false)
	@Enumerated(EnumType.STRING)
	private ItemStatus status=ItemStatus.AVAILABLE;
	
	@Column(name="Created_At",nullable = false)
	private LocalDateTime createdAt;
	
	@ManyToOne
	@JoinColumn(name="reported_by_id",nullable = false)
	private Student reportedBy;
	
	@OneToMany(mappedBy = "item")
	private List<Claim> claims;
	
	@PrePersist
	public void setCreatedAt() {
		this.createdAt=LocalDateTime.now();
	}
}
