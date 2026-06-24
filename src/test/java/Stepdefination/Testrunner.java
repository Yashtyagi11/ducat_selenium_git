package Stepdefination;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "C:\\Users\\yash\\Desktop\\ducat\\seleniumMaven\\src\\test\\resources\\featurefiles\\login.feature",//path to feature files
        glue = {"Stepdefination"},//path name for step defination
        plugin = {"pretty","html:target/login.html"},//reporting options
        monochrome = true,
        tags = "@invalid "
)


public class Testrunner {
}
