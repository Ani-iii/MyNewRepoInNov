package com.nt.Entity;

import java.time.ZonedDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.NamedSubgraph;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Subgraph;

@NamedEntityGraph(name="graph.program.search",
attributeNodes = {
		@NamedAttributeNode(value="parentBrands",subgraph = "parentBrands"),
		@NamedAttributeNode(value = "eligibleCriteria")},

subgraphs = {
		@NamedSubgraph(name = "parentBrands",
attributeNodes = {
		@NamedAttributeNode(value="brand",subgraph = "brandFamily")
}
		),
		@NamedSubgraph(
				name="brandFamily",
	attributeNodes = {
			@NamedAttributeNode(value = "brandFamily")
		}	
				)
}//end of subgraphs
		)//@NamedEntityGraph
public class Program {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "programId")
	private int programId;
	
	@Column(name = "programName")
	private String  programName; 
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ParentBrandsId",referencedColumnName = "ParentBrandsId")
	private ParentBrands parentBrands;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ClaimId",referencedColumnName = "ClaimId")
	private Claim claim;
	   
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "EnrollemetWorkFlowId",referencedColumnName = "EnrollemetWorkFlowId")
	private EnrollemetWorkFlow enrollemetWorkFlowID;
	
	@Column(name="ProgramDesc")
	private String programdesc;
	
	@Column(name="enrolementStartDt")
	private ZonedDateTime enrolementStartDt;
	
	@Column(name="enrolementEndDt")
	private ZonedDateTime enrolementEndDt;
	
	@Column(name="locatorStartDt")
	private  ZonedDateTime locatorStartDt;
	
	@Column(name="locatorEndDt")
	private ZonedDateTime locatorEndDt;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "EligibleCriteriaId",referencedColumnName = "EligibleCriteriaId")
	private EligibleCriteria eligibleCriteria;
	
	@Column(name="enrollementRequiredFl")
	private boolean enrollementRequiredFl;
	
	@Column(name="MassEnrollFl")
	private boolean massEnrollFl;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "EnrollementFormTypeId",referencedColumnName = "EnrollementFormTypeId")
	private EnrollementFormType enrollementFormType;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ProgramEnrollLevelId",referencedColumnName = "ProgramEnrollLevelId")
	private ProgramEnrollLevel programEnrollLevel;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ProgramUserTypeId",referencedColumnName = "ProgramUserTypeId")
	private ProgramUserType programUserType;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ProgramVerticalTypeId",referencedColumnName = "ProgramVerticalTypeId")
	private ProgramVerticalType programVerticalType;
	
	@Column(name="CreatedBy")
	private ZonedDateTime createdBy;
	
	@Column(name="LastModifiedDt")
	private ZonedDateTime lastModifiedDt;
	
	@Column(name="ModifiedBy")
	private String  lasModifiedBy;
	
	@Column(name="ProgramUid")
	private String programUid;

}
