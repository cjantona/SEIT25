package io.cucumber.pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SortableDataTables extends Page {

  public SortableDataTables(ChromeDriver driver) {
    super(driver);
  }

  public List<List<String>> getExampleOneRows() {
    List<List<String>> rows = new ArrayList<>();
    List<WebElement> tableRows = driver.findElements(By.cssSelector("#table1 tbody tr"));

    for (WebElement row : tableRows) {
      List<String> cells = new ArrayList<>();
      cells.add(row.findElement(By.cssSelector("td:nth-child(1)")).getText());
      cells.add(row.findElement(By.cssSelector("td:nth-child(2)")).getText());
      cells.add(row.findElement(By.cssSelector("td:nth-child(3)")).getText());
      cells.add(row.findElement(By.cssSelector("td:nth-child(4)")).getText());
      cells.add(row.findElement(By.cssSelector("td:nth-child(5)")).getText());
      rows.add(cells);
    }

    return rows;
  }
}
