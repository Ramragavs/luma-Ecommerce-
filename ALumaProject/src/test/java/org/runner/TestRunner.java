package org.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(
	    features = "D:\\HASIT WORKSPACE\\ALumaProject\\src\\test\\resources\\Cuucumber feature\\Luma.feature",
	    snippets=SnippetType.CAMELCASE,
	    glue="org.step",
	    plugin= {"html:target\\cucumber-report\\reporthtml.html",
				"junit:target\\cucumber-report\\xmlfile.xml",
				"json:target\\cucumber-report\\reportjson.json"}
	    )
public class TestRunner {

}
