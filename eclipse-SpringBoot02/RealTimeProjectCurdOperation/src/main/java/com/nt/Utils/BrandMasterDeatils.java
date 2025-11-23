package com.nt.Utils;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

public class BrandMasterDeatils {
	/*
	 * Initialization Of Rest Template.
	 * 
	 */
		@Autowired
		@Qualifier(value ="branRestTemplate")
		private RestTemplate brandRestTemplate;
	/*
	 * Building  the Rest templete  for idm services with default time out
	 * @param   builder  rest template builder 
	 * @return rest template 
	 * 
	 */

		@Bean(value="brandRestTemplate")
		public RestTemplate brandRestTemplate(RestTemplateBuilder builder) {
			return builder.setConnectTimeout(Duration.ofSeconds(4)).setReadTimeout(Duration.ofSeconds(4)).build())
		}
		/*
		 * initialization of inboxendpoint to read unread Inbox count
		 * 
		 */
		
		@Value("${brandmaster.base.endpoint}")
		private String brandEndPoint;
		
		
}
