package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReckonOrganisationPage {

	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(xpath = "//input[@name='accountname']")
	private WebElement orgName;
	
	@FindBy(xpath = "//input[@name='website']")
	private WebElement websiteEle;
	
	@FindBy(name = "industry")
	private WebElement industryDrop;
	
	@FindBy(name = "bill_street")
	private WebElement billaddress;
	
	@FindBy(id = "bill_city")
	private WebElement billcity;
	
	@FindBy(id = "bill_state")
	private WebElement billstate;
	
	@FindBy(id = "bill_country")
	private WebElement billcountry;
	
	@FindBy(id = "phone")
	private WebElement phone;
	
	@FindBy(name = "button")
	private WebElement savebtn;
	
	@FindBy(xpath = "//input[@value='Cancel ']")
	private WebElement cancelbtn;
	
	public ReckonOrganisationPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getWebsiteEle() {
		return websiteEle;
	}

	public WebElement getIndustryDrop() {
		return industryDrop;
	}

	public WebElement getBilladdress() {
		return billaddress;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getBillstate() {
		return billstate;
	}

	public WebElement getBillcountry() {
		return billcountry;
	}

	public WebElement getPhone() {
		return phone;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	
//	business login
	public void createOrganization(String orgname,WebDriver driver,String address,String city,String state,String country) {
		
		ReckonOrganisationPage rp = new ReckonOrganisationPage(driver);
		rp.getPlusicon().click();
		rp.getOrgName().sendKeys(orgname);
		rp.getBilladdress().sendKeys(address);
		rp.getBillcity().sendKeys(city);
		rp.getBillstate().sendKeys(state);
		rp.getBillcountry().sendKeys(country);
		rp.getSavebtn().click();
		
	}
	
	
}
