package rahulshettyacademy.reasources;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {
	public static ExtentReports getReporterObject() {
		// ExtentReports,ExtentSparkReporter
		File file = new File(System.getProperty("user.dir") + "\\reports\\index.html");
		ExtentSparkReporter reporter = new ExtentSparkReporter(file);
		reporter.config().setDocumentTitle("Test Results");
		reporter.config().setReportName("Web Automation Results");

		ExtentReports reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Tester", "Hasen Sab Karpudi");
		return reports;
	}
}
