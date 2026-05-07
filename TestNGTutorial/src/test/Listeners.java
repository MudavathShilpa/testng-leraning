package test;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: ");
    }

    @Override
    public void onTestFailure(ITestResult result) {
//        System.out.println("Test Failed: " + result.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
//        System.out.println("Test Skipped: " + result.getName());
    }
}
