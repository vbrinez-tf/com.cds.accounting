package com.cds.accounting.component;

import org.adempiere.base.IProcessFactory;
import org.compiere.process.ProcessCall;

import com.cds.accounting.process.Aging;
import com.cds.accounting.process.ClientAcctProcessor;

public class ProcessFactory implements IProcessFactory{

	@Override
	public ProcessCall newProcessInstance(String className) {
		if(className.equals("com.cds.accounting.process.ClientAcctProcessor"))
			return new ClientAcctProcessor();	
		if(className.equals("com.cds.accounting.process.Aging"))
			return new Aging();	
		return null;
	}

}
