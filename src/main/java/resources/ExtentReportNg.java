package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNg {

    public static ExtentReports getReportObject(){
        String path = System.getProperty("user.dir")+"//reports//index.html";
        // ExtentReport, ExtentSparkReporter == this are the classes used to generate the report
        ExtentSparkReporter reporter= new ExtentSparkReporter(path); // used to create report file and help to create some configuration and finally report it to main class(ExtentReports)
        reporter.config().setReportName("Web Automation Results");
        reporter.config().setDocumentTitle("Automation Test Results");

        ExtentReports rp= new ExtentReports(); // drive the whole report execution
        rp.attachReporter(reporter);
        rp.setSystemInfo("Tester","Sayli");
        return rp;
    }
}
