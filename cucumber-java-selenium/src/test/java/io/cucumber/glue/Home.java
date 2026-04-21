package io.cucumber.glue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.pages.SortableDataTables;
import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;

public class Home extends Context {

  private static final List<String> EXPECTED_HOME_EXAMPLES = List.of(
      "A/B Testing",
      "Add/Remove Elements",
      "Basic Auth (user and pass: admin)",
      "Broken Images",
      "Challenging DOM",
      "Context Menu",
      "Digest Authentication (user and pass: admin)",
      "Disappearing Elements",
      "Drag and Drop",
      "Dropdown",
      "Dynamic Content",
      "Dynamic Controls",
      "Dynamic Loading",
      "Entry Ad",
      "Exit Intent",
      "File Download",
      "File Upload",
      "Floating Menu",
      "Forgot Password",
      "Form Authentication",
      "Geolocation",
      "Horizontal Slider",
      "Infinite Scroll",
      "Inputs",
      "JavaScript Alerts",
      "JavaScript onload event error",
      "Key Presses",
      "Large & Deep DOM",
      "Multiple Windows",
      "Nested Frames",
      "Notification Messages",
      "Redirect Link",
      "Secure File Download",
      "Shadow DOM",
      "Shifting Content",
      "Slow Resources",
      "Sortable Data Tables",
      "Status Codes",
      "Typos",
      "WYSIWYG Editor");

  private static final List<List<String>> EXPECTED_TABLE_ONE_ROWS = List.of(
      List.of("Smith", "John", "jsmith@gmail.com", "$50.00", "http://www.jsmith.com"),
      List.of("Bach", "Frank", "fbach@yahoo.com", "$51.00", "http://www.frank.com"),
      List.of("Doe", "Jason", "jdoe@hotmail.com", "$100.00", "http://www.jdoe.com"),
      List.of("Conway", "Tim", "tconway@earthlink.net", "$50.00", "http://www.timconway.com"));

  public Home(Manager manager) {
    super(manager);
  }

  @Then("the displayed examples should exactly match the expected list")
  public void displayedExamplesShouldMatchExpectedList() {
    io.cucumber.pages.Home homePage = new io.cucumber.pages.Home(getDriver());
    List<String> actualNormalized = homePage.getExampleLinkNames().stream()
        .map(this::normalizeExampleName)
        .sorted()
        .collect(Collectors.toList());

    List<String> expectedNormalized = EXPECTED_HOME_EXAMPLES.stream()
        .map(this::normalizeExampleName)
        .sorted()
        .collect(Collectors.toList());

    List<String> missing = expectedNormalized.stream()
        .filter(e -> !actualNormalized.contains(e))
        .collect(Collectors.toList());

    List<String> unexpected = actualNormalized.stream()
        .filter(a -> !expectedNormalized.contains(a))
        .collect(Collectors.toList());

    assertTrue(missing.isEmpty() && unexpected.isEmpty(),
        "Homepage example mismatch.\nMissing: " + missing + "\nUnexpected extra: " + unexpected);
  }

  @When("^the '(.+)' example is opened$")
  public void theExampleIsOpened(String exampleName) {
    io.cucumber.pages.Home homePage = new io.cucumber.pages.Home(getDriver());
    if ("Basic Auth".equals(exampleName)) {
      homePage.openBasicAuthWithCredentials("admin", "admin");
      return;
    }
    homePage.openExample(exampleName);
  }

  @Given("valid credentials are supplied")
  public void validCredentialsAreSupplied() {
    // Credentials are applied when opening the Basic Auth page.
  }

  @Then("Congratulations should be displayed")
  public void congratulationsShouldBeDisplayed() {
    String message = getDriver().findElement(By.cssSelector("div.example p")).getText();
    assertTrue(message.contains("Congratulations!"));
    assertTrue(message.contains("proper credentials"));
  }

  @Then("the Example 1 table should display the expected 4 results")
  public void exampleOneTableShouldDisplayExpectedResults() {
    SortableDataTables sortableDataTablesPage = new SortableDataTables(getDriver());
    assertEquals(EXPECTED_TABLE_ONE_ROWS, sortableDataTablesPage.getExampleOneRows());
  }

  private String normalizeExampleName(String name) {
    return name
        .replace(" (user and pass: admin)", "")
        .trim();
  }
}