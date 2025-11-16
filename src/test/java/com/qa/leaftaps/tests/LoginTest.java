package com.qa.leaftaps.tests;

import org.testng.annotations.Test;

import com.qa.leaftaps.keyword.engine.KeyWordEngine;

/**
 * 
 * @author Vinoth Kumar S
 *
 */
public class LoginTest {
	
	public KeyWordEngine keyWordEngine;
	
	@Test
	public void loginTest(){
		keyWordEngine = new KeyWordEngine();
		keyWordEngine.startExecution("login");
	}
	
	
}
