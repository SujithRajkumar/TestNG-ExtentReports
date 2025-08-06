package com.elevateNow.Testscripts;

import java.io.IOException;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.elevateNow.generic.Baseclass;
import com.elevateNow.generic.FileLibrary;
import com.elevateNow.pom.HomePOM;
import com.elevateNow.pom.PatientPOM;
import com.elevateNow.provisions.WebDriverCommonLibrary;

@Test
public class CreatePatientAssignMedicine extends Baseclass {
	
	public void addPatient() throws IOException, InterruptedException
	{
		SignIn signIn=new SignIn();
		HomePOM homePOM=signIn.adminSignIn(driver);
		FileLibrary F = new FileLibrary();
		String cpName=F.propertydata("cpName");
		String cpMobileNumber=F.propertydata("cpMobileNumber");
		String cpEmailAddress=F.propertydata("cpEmailAddress");
		String cpResidenceAddress=F.propertydata("cpResidenceAddress");
		String cpCity=F.propertydata("cpCity");
		String cpState=F.propertydata("cpState");
		String cpPincode=F.propertydata("cpPincode");
		String cpDateOfBirth=F.propertydata("cpDateOfBirth");
		WebDriverCommonLibrary w=new WebDriverCommonLibrary();
		Thread.sleep(3000);
		signIn.signOut(driver,w);
		homePOM.getPatientDropDown().click();
		w.expWait(driver, homePOM.getPatientButtonBy());
		homePOM.getPatientButton().click();
		PatientPOM patientPOM=new PatientPOM(driver);
		Reporter.log("Patient Page Launched", true);
		patientPOM.getAddPatientButton().click();
		Reporter.log("Create Patient Page Launched", true);
		patientPOM.getCpName().click();
		patientPOM.setCpName(cpName);
		patientPOM.getCpMobileNumber().click();
		patientPOM.setCpMobileNumber(cpMobileNumber);
		patientPOM.getCpEmailAddress().click();
		patientPOM.setCpEmailAddress(cpEmailAddress);
		patientPOM.getCpSelectGenderDropDown().click();
		patientPOM.getCpMale().click();
		patientPOM.getCpResidenceAddress().click();
		patientPOM.setCpResidenceAddress(cpResidenceAddress);
		patientPOM.getCpCity().click();
		patientPOM.setCpCity(cpCity);
		patientPOM.getCpState().click();
		patientPOM.setCpState(cpState);
		patientPOM.getCpPincode().click();
		patientPOM.setCpPincode(cpPincode);
//		patientPOM.getCpDateOfBirth().click();
//		patientPOM.setCpDateOfBirth(cpDateOfBirth);
		w.scroll(driver);
		w.expWait(driver, patientPOM.getCpSaveDetailsButtonBy());
		patientPOM.getCpSaveDetailsButton().click();
		Reporter.log("Patient Created", true);
		Thread.sleep(3000);
		signIn.signOut(driver,w);
		
		
	
	}

}
