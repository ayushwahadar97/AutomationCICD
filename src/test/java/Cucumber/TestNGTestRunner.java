package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/Cucumber",glue="RahulShettyAcademy.stepDefinitions",monochrome=true,
tags= "@Regression", plugin={"html:target/cucumber.html"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests{

}


//Cucumber will by default print the result in encoded format.
//So, to print the result in readable format. (Use monochrome=true)
//And if you want to generate html report - (plugin = {"html:target/cucumber.html"})
//{html} is what kind of report u want & {target/cucumber.html} -where report is stored . It should be in key value pair.

//Inorder to scan TestNG Code -Cucumber Runner Class will extend -AbstractTestNGCucumberTests class.