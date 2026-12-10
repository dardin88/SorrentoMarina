package theboys.sorrentomarina.e2e;


import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 *@author theboys
 */
public class SystemTestCase  {

  protected static WebDriver driver;

  /**
   * Setup  della classe di testing
   *
   */
  @BeforeClass
  public static void setupClass() {
    ChromeOptions chromeOptions = new ChromeOptions();
    chromeOptions.addArguments("--headless"); // per non lanciare gui
    // Selenium Manager (integrato in Selenium 4.6+) risolve automaticamente il driver
    driver = new ChromeDriver(chromeOptions);
  }

  /*
  @AfterAll
  public static void tearDown() {
    driver.close();
  }

   */
}
