package com.nt.Cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.nt.Utils.BrandMasterDeatils;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class BrandMasterCache {
	
	
	private BrandMasterDeatils  brandMasterDetails;
	
	/*
	 *  caching   brand master data as a concurrent hash map
	 */
	
	public static ConcurrentHashMap<String, Map<String, Object>> brandMasterCahce= new ConcurrentHashMap<>();
	
	/*
	 * retrives all brand  list
	 * @param name  name
	 * @return Map<String,Object> map 
	 */
	
 public Map<String,Object>  getBrandList( String name){
	 
	 return brandMasterCahce.get(name); 
 }
 
 public void refreshCache() {
	log.info("refreshing brand master code"); 
	try {
		
		Map<String, Map<String,Object>> allBrandDeatils=brandMasterDetails.
		
	} catch (Exception e) {
		// TODO: handle exception
	}
 }
 }
 
}
