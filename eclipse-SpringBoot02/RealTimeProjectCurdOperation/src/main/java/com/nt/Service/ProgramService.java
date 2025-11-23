package com.nt.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.nt.Data.PageData;
import com.nt.Data.ProgramSearch;
import com.nt.Data.ProgramSearchCriteria;
import com.nt.Data.SearchParameters;
import com.nt.Repository.CompanyBasicRepository;
import com.nt.Repository.CompanyRepository;
import com.nt.Repository.EligibleCriteriaRepository;
import com.nt.Repository.LocatorWithParentBrandRepository;
import com.nt.Repository.ParentBrandsRepository;
import com.nt.Repository.ProgramRepository;
import com.nt.Repository.UserRepository;
import com.nt.Utils.ProgramDataMapper;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class ProgramService {
@Autowired
	private ProgramRepository programRepository;
@Autowired
private ParentBrandsRepository parentBrandRepository;
@Autowired
private UserRepository userRepository;

@Autowired
private EligibleCriteriaRepository eligibleCriteriaRepository;

@Autowired
private LocatorWithParentBrandRepository locatorWithParentBrandRepository;

@Autowired
private CompanyBasicRepository companyBasicRepository;

@Autowired
private CompanyRepository companyRepository;

@Autowired
private ProgramDataMapper programDataMapper;



public PageData<ProgramSearch>  searchProgram(SearchParameters<ProgramSearchCriteria> criteria,String userId,List<Object> roles){
	  
	  try {
		  return programDao.searchProgram(criteria,userId,roles);
		
	}catch (ConfigDataResourceNotFoundException|ResponseStatusException exception) {
		throw exception;
	} 
	  catch (Exception exception) {
	log.error("Exception in program search",exception);
	throw new ResponseStatusException(HttpStatusCode.INTERNAL_SERVER_ERROR,"erroe while search the program Deatils");
	}
	  
}   

}
