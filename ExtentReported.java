package MavenPractise.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReported {
	
	
	public static ExtentReports getReportobject()
	{
		String Path = System.getProperty("user.dir")+"/reports/index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(Path);
		reporter.config().setDocumentTitle("Test Resultst");
		reporter.config().setReportName("We automation result");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Ilyas");
		
		return extent;
		
	}

}
