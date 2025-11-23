package com.nt.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nt.Constants.ProgramStatus;
import com.nt.Repository.EligibleCriteriaRepository;
import com.nt.Repository.ProgramRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
@Transactional
public class ProgramDao {
	
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private EligibleCriteriaRepository eligibleCriteriaRepository;
	
	@Autowired
	private  ProgramStatus programStatus;
	

	
	
}
