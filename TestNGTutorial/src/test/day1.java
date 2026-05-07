package test;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day1 {

    @Test(groups = {"Smoke"})
    public void Demo() {
        System.out.println("hello");
    }

    @Parameters({"URL","APIKEY"})
    @Test
    public void name(String urlname, String key) {
        System.out.println("shilpa");
        System.out.println(urlname);
        System.out.println(key);
    }

    @AfterTest
    public void after() {
        System.out.println("after work");
    }

    @AfterSuite
    public void Afsuite() {
        System.out.println("after suite");
    }
}
