package com.tap_demo1.stepdefinitions;
import com.tap_demo1.utils.ElementUtils;
import org.junit.Assert;
import com.tap_demo1.driverfactory.DriverFactory;
import com.tap_demo1.pages.BankingApplicationsUtilizeAePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class BankingApplicationsUtilizeAe extends DriverFactory {
BankingApplicationsUtilizeAePage bankingPage = new BankingApplicationsUtilizeAePage(driver);
@Given("the user is on the user profile section")
public void the_user_is_on_the_user_profile_section() {
bankingPage.navigateToUserProfileSection();
}
@When("I enter personal information with name {string}, address {string}, and phone number {string}")
public void i_enter_personal_information_with_name_address_and_phone_number(String name, String address, String phone_number) {
bankingPage.enterPersonalInformation(name, address, phone_number);
}
@When("I simulate a failure in the encryption process")
public void i_simulate_a_failure_in_the_encryption_process() {
bankingPage.simulateEncryptionFailure();
}
@When("I click on the {string} button")
public void i_click_on_the_button(String buttonName) {
bankingPage.clickButton(buttonName);
}
@Then("the application displays an error message regarding encryption failure")
public void the_application_displays_an_error_message_regarding_encryption_failure() {
bankingPage.isEncryptionFailureErrorMessageDisplayed();
}
@Then("there are no new entries stored in the database")
public void there_are_no_new_entries_stored_in_the_database() {
bankingPage.checkForNewEntriesInDatabase();
}
@Then("the user is prompted to retry the action")
public void the_user_is_prompted_to_retry_the_action() {
bankingPage.isRetryPromptDisplayed();
}
@Then("the user data remains unchanged in the database")
public void the_user_data_remains_unchanged_in_the_database() {
bankingPage.isUserDataUnchangedInDatabase();
}
@When("the application simulates a scenario where data is not encrypted")
public void the_application_simulates_a_scenario_where_data_is_not_encrypted() {
bankingPage.simulateUnencryptedDataScenario();
}
@Then("the application should display an error message regarding unencrypted data")
public void the_application_should_display_an_error_message_regarding_unencrypted_data() {
bankingPage.isUnencryptedDataErrorMessageDisplayed();
}
@Then("no data should be displayed to the user")
public void no_data_should_be_displayed_to_the_user() {
bankingPage.isNoDataDisplayed();
}
@Then("the user should be informed of the issue and advised to contact support")
public void the_user_should_be_informed_of_the_issue_and_advised_to_contact_support() {
bankingPage.isSupportContactMessageDisplayed();
}
@Then("the database should remain unchanged")
public void the_database_should_remain_unchanged() {
bankingPage.isDatabaseUnchanged();
}
@When("the admin selects the file containing unencrypted batch data")
public void the_admin_selects_the_file_containing_unencrypted_batch_data() {
bankingPage.selectUnencryptedBatchFile();
}
@Then("the application displays an error message regarding unencrypted batch data")
public void the_application_displays_an_error_message_regarding_unencrypted_batch_data() {
bankingPage.isUnencryptedBatchErrorMessageDisplayed();
}
@Then("the admin is prompted to correct the data and retry")
public void the_admin_is_prompted_to_correct_the_data_and_retry() {
bankingPage.isAdminPromptedToCorrectData();
}
@When("the application attempts to submit feedback data that is not encrypted")
public void the_application_attempts_to_submit_feedback_data_that_is_not_encrypted() {
bankingPage.attemptToSubmitUnencryptedFeedback();
}
@Then("no feedback should be stored in the database")
public void no_feedback_should_be_stored_in_the_database() {
bankingPage.checkForFeedbackInDatabase();
}
@Then("the user should be informed of the issue and advised to correct it")
public void the_user_should_be_informed_of_the_issue_and_advised_to_correct_it() {
bankingPage.isFeedbackCorrectionMessageDisplayed();
}
@When("the application attempts to generate a statement with unencrypted data")
public void the_application_attempts_to_generate_a_statement_with_unencrypted_data() {
bankingPage.attemptToGenerateUnencryptedStatement();
}
@Then("no statement should be generated or stored in the database")
public void no_statement_should_be_generated_or_stored_in_the_database() {
bankingPage.checkForStatementInDatabase();
}
@When("the notification data is not encrypted")
public void the_notification_data_is_not_encrypted() {
bankingPage.setNotificationDataAsUnencrypted();
}
@Then("the application displays an error message regarding unencrypted notification data")
public void the_application_displays_an_error_message_regarding_unencrypted_notification_data() {
bankingPage.isUnencryptedNotificationErrorMessageDisplayed();
}
@When("the user enters {string} for personal information")
public void the_user_enters_for_personal_information(String data_size) {
bankingPage.enterDataSizeForPersonalInformation(data_size);
}
@Then("the maximum data size is successfully saved")
public void the_maximum_data_size_is_successfully_saved() {
bankingPage.isMaxDataSizeSaved();
}
@Then("the data is stored in the database")
public void the_data_is_stored_in_the_database() {
bankingPage.isDataStoredInDatabase();
}
@Then("the retrieved data is in an encrypted format")
public void the_retrieved_data_is_in_an_encrypted_format() {
bankingPage.isDataEncrypted();
}
@Then("the data cannot be read in plain text")
public void the_data_cannot_be_read_in_plain_text() {
bankingPage.isDataNotReadableInPlainText();
}
@Then("the encryption method is confirmed as AES with 256-bit keys")
public void the_encryption_method_is_confirmed_as_AES_with_256_bit_keys() {
bankingPage.isEncryptionMethodAES256();
}

@When("the user clicks the view profile button")
public void the_user_clicks_the_view_profile_button() {
bankingApplicationsUtilizeAe.clickViewProfileButton();
}
@When("i clickElement on the save button")
public void i_click_on_the_save_button() {
bankingApplicationsUtilizeAe.clickSaveButton();
}
@When("the admin clicks on the upload button")
public void the_admin_clicks_on_the_upload_button() {
bankingApplicationsUtilizeAe.clickUploadButton();
}
@When("the user clicks the submit button")
public void the_user_clicks_the_submit_button() {
bankingApplicationsUtilizeAe.clickSubmitButton();
}
@When("the user clicks the download button")
public void the_user_clicks_the_download_button() {
bankingApplicationsUtilizeAe.clickDownloadButton();
}
@Then("the user is informed of the issue advised to contact support")
public void the_user_is_informed_of_the_issue_advised_to_contact_support() {
bankingApplicationsUtilizeAe.isSupportContactMessageDisplayed();
}
@When("the user clicks on the save button")
public void the_user_clicks_on_the_save_button() {
bankingApplicationsUtilizeAe.clickSaveButton();
}
@Then("the database remains unchanged")
public void the_database_remains_unchanged() {
bankingApplicationsUtilizeAe.isDatabaseChanged();
}
@When("the user triggers a new notification")
public void the_user_triggers_a_new_notification() {
bankingApplicationsUtilizeAe.triggerNewNotification();
}
@Then("the application displays an error message regarding unencrypted data")
public void the_application_displays_an_error_message_regarding_unencrypted_data() {
bankingApplicationsUtilizeAe.isErrorMessageDisplayed();
}
@Then("no new data is stored in the database")
public void no_new_data_is_stored_in_the_database() {
bankingApplicationsUtilizeAe.isNewDataStored();
}
@Then("no notification is generated or stored in the database")
public void no_notification_is_generated_or_stored_in_the_database() {
bankingApplicationsUtilizeAe.isNotificationGenerated();
}
}