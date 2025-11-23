package com.nt.Repository;

import java.awt.print.Pageable;
import java.util.Optional;

import org.hibernate.query.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.nt.Entity.Program;

public interface ProgramRepository extends   CrudRepository<Process, Integer>,JpaSpecificationExecutor<Program>  {
	
//retrives program for a given programId	
	Optional<Program> findByProgramId(Integer programId);
	
	//retrives param for a given program code	
	Optional<Program> findTopByProgramCode(String programCode);
	
	//retrives program for a given programName	
		Optional<Program> findByProgramName(String  programName);
/*
 * restrives program given Specification 
 * @param specicifction  specification
 * @paramn   list of parent companies
 * 
 */
	
		@EntityGraph(value = "graph.program.search",type = EntityGraph.EntityGraphType.LOAD)
		Page  findAll(Specification<Program> specification,Pageable pageable);

		Boolean exitestByProgramName(String name);
		
		Long countByclaimId(Integer claimId);

}
