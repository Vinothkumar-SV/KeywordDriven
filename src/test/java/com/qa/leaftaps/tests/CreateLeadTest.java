package com.qa.leaftaps.tests;

import org.testng.annotations.Test;

import com.qa.leaftaps.keyword.engine.KeyWordEngine;

public class CreateLeadTest {

	public KeyWordEngine keyWordEngine;
	@Test
	public void runCreateLead(){
		keyWordEngine = new KeyWordEngine();
		keyWordEngine.startExecution("createlead");
	}

}
