package com.nt.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
@Data
public class ParentBrands {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name =" ParentBrandsId")
	private int parentBrandsId;

}
