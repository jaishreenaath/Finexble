package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TradePageObjects {
	
	WebDriver driver;
	
	public TradePageObjects(WebDriver driver)
	{
		
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath  = "(//ul//li//a[.='Trade'])[1]")
	private WebElement tradelink;
	
	@FindBy(xpath ="(//div//a[.='Spot'])[1]")
	private WebElement spotlink;
	
	@FindBy(id = "searchtextbox_USDT")
	private WebElement searchasset;
	
	@FindBy(xpath = "//tbody[@id='livemarket_USDT']//tr//td[contains(.,'BNB')]")
	private WebElement selectpair;
	
	@FindBy(xpath = "//div[@class='buyorderform']//descendant-or-self::input[@id='buyprice']")
	private WebElement buyprice;
	
	@FindBy(xpath = "//div[@class='buyorderform']//descendant-or-self::input[@id='buyvolume']")
	private WebElement buyvolume;
	
	@FindBy(xpath = "//div[@class='buyorderform']//descendant-or-self::input[@id='buylimit_order']")
	private WebElement limitbuybtn;

	

	public WebElement getTradelink() {
		return tradelink;
	}

	public WebElement getSpotlink() {
		return spotlink;
	}

	public WebElement getSearchasset() {
		return searchasset;
	}

	public WebElement getSelectpair() {
		return selectpair;
	}

	public WebElement getBuyprice() {
		return buyprice;
	}

	public WebElement getBuyvolume() {
		return buyvolume;
	}

	public WebElement getLimitbuybtn() {
		return limitbuybtn;
	}
	
	
	
}
