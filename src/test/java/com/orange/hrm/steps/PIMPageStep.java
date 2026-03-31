package com.orange.hrm.steps;

import com.orange.hrm.pages.PIMPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class PIMPageStep {

	private PIMPage pimPage;

	public PIMPageStep(PIMPage pimPage) {
		this.pimPage = pimPage;
	}

	@Given("user click in pim link")
	public void user_click_in_pim_link() {

		pimPage.clickOnPIMLink();
	}

	@Given("user click on add employee button")
	public void user_click_on_add_employee_button() {

		pimPage.clickOnAddEmployeeButton();
	}

	@When("user enter first name and last name")
	public void user_enter_first_name_and_last_name() {
		pimPage.addEmployee("Sonali", "Bhosale");

	}

	@When("user click on save button")
	public void user_click_on_save_button() {

		pimPage.clickOnSaveButton();

		// get Values in Test Context
		String id = LoginPageStep.testContext.getId();

		String a = LoginPageStep.testContext.get("id").toString();
		System.out.println(a);

		System.out.println(id);

	}
}
