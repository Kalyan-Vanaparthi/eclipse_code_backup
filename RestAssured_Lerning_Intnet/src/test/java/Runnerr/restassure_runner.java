package Runnerr;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions(	features = "C:\\WorkSpace\\RestAssured_Lerning_Intnet\\src\\test\\resources\\Restassureapi.feature",
					glue={"stepDefinition"},monochrome=true,
					plugin = {"pretty","html:target//cucumber-report.html"}
				)


public class restassure_runner {
	
}	