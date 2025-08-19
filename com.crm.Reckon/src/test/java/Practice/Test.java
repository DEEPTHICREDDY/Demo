package Practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;

import com.Reckon.GenericLibrary.BaseClass;
import com.Reckon.GenericLibrary.ExcelUtilities;
import com.Reckon.GenericLibrary.ListenerImplementation;

import ObjectRepository.ReckonHomePage;
import ObjectRepository.ReckonOrganisationPage;

@Listeners(ListenerImplementation.class)
public class Test extends BaseClass{
	@org.testng.annotations.Test
	public void practice() throws InterruptedException, EncryptedDocumentException, IOException {
		ExcelUtilities e =new ExcelUtilities();
		ReckonHomePage rh = new ReckonHomePage(driver);
		rh.clickonOrganisation(driver);
		String name =e.readDataFromExcel("TestingData", 1, 0);
		String address =e.readDataFromExcel("TestingData", 1, 1);
		String city =e.readDataFromExcel("TestingData", 1, 2);
		String state =e.readDataFromExcel("TestingData", 1, 3);
		String country =e.readDataFromExcel("TestingDat", 1, 4);
		ReckonOrganisationPage rp = new ReckonOrganisationPage(driver);
		rp.createOrganization(name, driver, address, city, state, country);
		Thread.sleep(4000);
	}
	
}
