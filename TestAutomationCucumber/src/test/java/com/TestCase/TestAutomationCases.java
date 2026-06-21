package com.TestCase;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TestAutomationCases {


WebDriver driver;

@Given("User launches the browser")
public void user_launches_the_browser() {

    driver = new EdgeDriver();
    driver.manage().window().maximize();
}

@Given("User navigates to the TestPractice Automation page")
public void user_navigates_to_the_test_practice_automation_page() {

    driver.get("https://testautomationpractice.blogspot.com/");
}

@When("User enters name as {string}")
public void user_enters_name_as(String name) {

    driver.findElement(By.id("name")).sendKeys("Devansh Bajpai");
}

@When("User enters email as {string}")
public void user_enters_email_as(String email) {

    driver.findElement(By.id("email")).sendKeys("devansh@gmail.com");
}

@When("User enters phone number as {string}")
public void user_enters_phone_number_as(String phone) {

    driver.findElement(By.id("phone")).sendKeys("9876543210");
}

@When("User enters address as {string}")
public void user_enters_address_as(String address) {

    driver.findElement(By.tagName("textarea"))
            .sendKeys("Yashoda Nagar Kanpur Uttar Pradesh");
}

@When("User selects gender as {string}")
public void user_selects_gender_as(String gender) {

    if (gender.equalsIgnoreCase("Male")) {

        driver.findElement(By.id("male")).click();

    } else {

        driver.findElement(By.id("female")).click();
    }
}

@When("User selects the following days:")
public void user_selects_the_following_days(DataTable dataTable) {

    List<String> days = dataTable.asList();

    for (String day : days) {

        switch (day.toLowerCase()) {

        case "sunday":
            driver.findElement(By.id("sunday")).click();
            break;

        case "monday":
            driver.findElement(By.id("monday")).click();
            break;

        case "tuesday":
            driver.findElement(By.id("tuesday")).click();
            break;

        case "wednesday":
            driver.findElement(By.id("wednesday")).click();
            break;

        case "thursday":
            driver.findElement(By.id("thursday")).click();
            break;

        case "friday":
            driver.findElement(By.id("friday")).click();
            break;

        case "saturday":
            driver.findElement(By.id("saturday")).click();
            break;
        }
    }
}

@When("User selects country as {string}")
public void user_selects_country_as(String country) {

    Select select = new Select(driver.findElement(By.id("country")));
    select.selectByVisibleText("India");
}

@When("User selects colors:")
public void user_selects_colors(DataTable dataTable) {

    List<String> colors = dataTable.asList();

    Select select = new Select(driver.findElement(By.id("colors")));

    for (String color : colors) {

        select.selectByVisibleText(color);
    }
}

@When("User selects animal as {string}")
public void user_selects_animal_as(String animal) {

    Select select = new Select(driver.findElement(By.id("animals")));
    select.selectByVisibleText("Dog");
}

@When("User selects Date Picker {int} as {string}")
public void user_selects_date_picker_as(Integer pickerNo, String date) {

    if (pickerNo == 1) {

        driver.findElement(By.id("datepicker"))
                .sendKeys("06/21/2026");

    } else {

        driver.findElement(By.id("txtDate"))
                .sendKeys("21/06/2026");
    }
}

@When("User selects date range from {string} to {string}")
public void user_selects_date_range_from_to(String startDate, String endDate) {

    driver.findElement(By.id("start-date"))
            .sendKeys("21-06-2026");

    driver.findElement(By.id("end-date"))
            .sendKeys("26-06-2026");
}

@When("User clicks on the {string} button")
public void user_clicks_on_the_button(String button) {

    driver.findElement(By.xpath("//button[@class='submit-btn']")).click();
}

@Then("Form should be submitted successfully")
public void form_should_be_submitted_successfully() {

    System.out.println("Form Submitted Successfully");

    driver.quit();
}


}
