package io.cucumber.pages;

import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class Home extends Page {

  public Home(ChromeDriver driver) {
    super(driver);
  }

  @FindBy(css = "h1")
  private WebElement title;

  @FindBy(css = "#content ul li a")
  private List<WebElement> exampleLinks;

  public WebElement getTitle() {
    return title;
  }

  public List<String> getExampleLinkNames() {
    return exampleLinks.stream().map(WebElement::getText).collect(Collectors.toList());
  }

  public void openExample(String exampleName) {
    WebElement link = driver.findElement(By.linkText(exampleName));
    link.click();
    waitForPageLoad();
  }

  public void openBasicAuthWithCredentials(String username, String password) {
    WebElement link = driver.findElement(By.linkText("Basic Auth"));
    String href = link.getAttribute("href");
    String withCreds = href.replace("https://", "https://" + username + ":" + password + "@");
    driver.get(withCreds);
    waitForPageLoad();
  }

  public String getBasicAuthValidationMessage() {
    return driver.findElement(By.cssSelector("div.example p")).getText();
  }

  public void refresh() {
    driver.navigate().refresh();
    System.out.println("Refreshed page");
  }
}
