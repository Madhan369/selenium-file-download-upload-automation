package basics;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class FileDownloadUploadTest {

	WebDriver driver;
	String downloadPath;
	String downloadedFilePath;

	@BeforeClass
	public void setup() {

		String projectPath = System.getProperty("user.dir");

		downloadPath = projectPath + File.separator + "src" + File.separator + "test" + File.separator + "resources"
				+ File.separator + "Download";

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", downloadPath);
		prefs.put("download.prompt_for_download", false);
		prefs.put("safebrowsing.enabled", true);

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);

		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
	}

	@Test(priority = 1)
	public void downloadFile() throws InterruptedException {

		deleteExistingDownloadFiles();

		driver.get("https://www.leafground.com/dashboard.xhtml");

		driver.findElement(By.id("menuform:j_idt43")).click();
		driver.findElement(By.id("menuform:m_file")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h5[contains(text(),'Upload')]")));

		// Click Download
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Download']"))).click();

		File downloadedFile = new File(downloadPath + File.separator + "TestLeaf Logo.png");

		// Wait for download

		File tempFile = new File(downloadPath + File.separator + "TestLeaf Logo.png.crdownload");

		for (int i = 0; i < 10; i++) {
			if (downloadedFile.exists() && !tempFile.exists()) {
				break;
			}
			Thread.sleep(1000);
		}

		Assert.assertTrue(downloadedFile.exists(), "Download Failed!");

		downloadedFilePath = downloadedFile.getAbsolutePath();

		System.out.println("Downloaded File Path: " + downloadedFilePath);
	}

	@Test(priority = 2, dependsOnMethods = "downloadFile")
	public void uploadDownloadedFile() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h5[contains(text(),'Upload')]")));

		// Upload the downloaded file
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(downloadedFilePath);

		System.out.println("Upload completed using downloaded file");
	}

	public void deleteExistingDownloadFiles() {

		File folder = new File(downloadPath);

		if (folder.exists() && folder.isDirectory()) {
			File[] files = folder.listFiles();

			if (files != null) {
				for (File file : files) {
					if (file.getName().contains("TestLeaf")) {
						file.delete();
					}
				}
			}
		}
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}