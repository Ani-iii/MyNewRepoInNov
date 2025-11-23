package com.nt.JWT;

import java.util.Base64;

public class JWTDecoder {

	public String decodeJWT(String jwt) {
		
		return decodeJWTString(jwt);
	}

	private String decodeJWTString(String jwtString) {
		String[] jwtTokenstr =jwtString.split("\\.");
		try {
			if (jwtTokenstr.length==3) {
				Base64 base64URL=new  Base64(true);
				String jwtBody= new String(base64URL.de)
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	
		return null;
	}
}
