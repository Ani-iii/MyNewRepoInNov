package com.nt.Controller;

import java.awt.PageAttributes.MediaType;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ValidationUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Entity.Program;
import com.nt.JWT.JWTDecoder;
import com.nt.Service.ProgramService;
import com.nt.Utils.AccountApiUtils;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.TableGenerator;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@Slf4j
@Tag(name = "program",description = "Manage all program Oparations")
public class ProgramController {
	@Autowired
	private JWTDecoder  jwtDecoder;

	@Autowired
	@Qualifier("validation")
	private ValidationUtils  validationUtils;
	
	@Autowired
	private ProgramService programService;
	
	@Autowired
	private ResourceLoader resourseLoader;
	
	/*
	 * Method to create a program
	 * 
	 * @Paream details  details
	 * @param headers headers
	 * @return Entity Object
	 * 
	 */
	@PostMapping(path = "/program/search",
			produces = MediaType.APPLICATION_JSON_VALUE,consumes =MediaType.APPLICATION_JSON_VALUE )
	public ResponseEntity<Object>	createProgram(@Valid  @RequestBody  ProgramDetails program ,Map<String, Object>  header){
		String userid= jwtDecoder.
		
		
		
		return new ResponseEntity<Object>( HttpStatus.OK);
	}
}