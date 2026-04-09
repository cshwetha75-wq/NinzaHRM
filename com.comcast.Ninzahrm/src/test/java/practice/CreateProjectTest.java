package practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.baseutility.BaseClass;
import com.ninza.hrm.objectRepositoryutility.CreateEmployee;
import com.ninza.hrm.objectRepositoryutility.CreateProjectPage;
import com.ninza.hrm.objectRepositoryutility.HomePage;

public class CreateProjectTest extends BaseClass {

	@Test
	public void createProjectPage() throws EncryptedDocumentException, IOException, InterruptedException {

		String actpname = eLib.getDataFromExcel("org", 1, 1) + jLib.getRandomNumber();
		String maname = eLib.getDataFromExcel("org", 1, 3) + jLib.getRandomNumber();
		int Valueindex = eLib.getintDataFromExcel("org", 1, 4);

		HomePage hp = new HomePage(driver);
		hp.getPrjctlink().click();
		

		CreateProjectPage cp = new CreateProjectPage(driver);
		cp.createProject(actpname, maname, Valueindex);

		WebElement project = driver.findElement(By.xpath("//tr/td[text()='" + actpname + "']"));

		String createdpname = project.getText();
		Assert.assertEquals(actpname, createdpname);
		System.out.println(actpname + "==" + createdpname);

		hp.getEmplink().click();

		String actename = eLib.getDataFromExcel("org", 4, 1) + jLib.getRandomNumber();
		String email = actename + eLib.getDataFromExcel("org", 4, 2);
		String phone = eLib.getDataFromExcel("org", 4, 3);
		String username = eLib.getDataFromExcel("org", 4, 4) + jLib.getRandomNumber();
		String designa = eLib.getDataFromExcel("org", 4, 5);
		String exp = eLib.getDataFromExcel("org", 4, 6);
		CreateEmployee ce = new CreateEmployee(driver);

		ce.createEmp(actename, email, phone, username, designa, exp, actpname);

		WebElement emp = driver.findElement(By.xpath("//tr/td[3][text()='" + actename + "']"));

		String createdename = emp.getText();
		Assert.assertEquals(actename, createdename);
		System.out.println(actename + "==" + createdename);

		Thread.sleep(2000);

	}
}
