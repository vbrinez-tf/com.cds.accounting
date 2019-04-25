package com.cds.accounting.component;

import org.adempiere.base.IProcessFactory;
import org.compiere.process.ProcessCall;

import com.cds.accounting.process.ClientAcctProcessor;

public class ProcessFactory implements IProcessFactory{

	@Override
	public ProcessCall newProcessInstance(String className) {
		if(className.equals("com.cds.accounting.process.ClientAcctProcessor"))
			return new ClientAcctProcessor();		
		return null;
	}

}
