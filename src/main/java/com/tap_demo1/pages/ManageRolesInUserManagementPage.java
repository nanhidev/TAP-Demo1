package com.tap_demo1.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.tap_demo1.utils.ElementUtils;
import org.junit.Assert;
import java.util.List;

public class ManageRolesInUserManagementPage {
    private WebDriver driver;
    private ElementUtils elementUtils;

    public ManageRolesInUserManagementPage(WebDriver driver) {
        this.driver = driver;
        this.elementUtils = new ElementUtils(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "rolesTab")
    private WebElement rolesTab;
    @FindBy(id = "rolesList")
    private WebElement rolesList;
    @FindBy(id = "searchBar")
    private WebElement searchBar;
    @FindBy(id = "searchButton")
    private WebElement searchButton;
    @FindBy(id = "createButton")
    private WebElement createButton;
    @FindBy(id = "roleNameField")
    private WebElement roleNameField;
    @FindBy(id = "roleDescriptionField")
    private WebElement roleDescriptionField;
    @FindBy(id = "createButtonInModal")
    private WebElement createButtonInModal;
    @FindBy(id = "successMessage")
    private WebElement successMessage;
    @FindBy(id = "modal")
    private WebElement modal;
    @FindBy(id = "editIcon")
    private WebElement editIcon;
    @FindBy(id = "saveButton")
    private WebElement saveButton;
    @FindBy(id = "toggleButton")
    private WebElement toggleButton;
    @FindBy(id = "paginationControls")
    private WebElement paginationControls;
    @FindBy(css = ".role-item")
    private List<WebElement> roleItems;

    public void navigateToUserManagementModule() {
        // Logic to navigate to User Management module
    }

    public void clicksOnRolesTab() {
        try {
            elementUtils.clickElement(rolesTab);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void observeDisplayedRolesList() {
        try {
            Assert.assertTrue("Roles list is not displayed!", elementUtils.isElementDisplayed(rolesList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRolesListDisplayed() {
        try {
            Assert.assertTrue("Roles list should be displayed!", elementUtils.isElementDisplayed(rolesList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterRoleInSearchBar(String roleName) {
        try {
            elementUtils.clearAndSendKeys(searchBar, roleName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clicksOnSearchButton() {
        try {
            elementUtils.clickElement(searchButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRolesListUpdated() {
        try {
            String searchTerm = elementUtils.getElementText(searchBar);
            boolean found = false;
            for (WebElement role : roleItems) {
                if (role.getText().toLowerCase().contains(searchTerm.toLowerCase())) {
                    found = true;
                    break;
                }
            }
            Assert.assertTrue("Roles list did not update correctly based on search term!", found);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void verifyCorrectRolesDisplayed(List<String> expectedRoleNames) {
        try {
            for (String expectedRole : expectedRoleNames) {
                boolean found = false;
                for (WebElement role : roleItems) {
                    if (role.getText().equalsIgnoreCase(expectedRole)) {
                        found = true;
                        break;
                    }
                }
                Assert.assertTrue("Expected role " + expectedRole + " is not displayed!", found);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clicksOnCreateButton() {
        try {
            elementUtils.clickElement(createButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterRoleName(String roleName) {
        try {
            elementUtils.clearAndSendKeys(roleNameField, roleName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterRoleDescription(String description) {
        try {
            elementUtils.clearAndSendKeys(roleDescriptionField, description);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clicksOnCreateButtonInModal() {
        try {
            elementUtils.clickElement(createButtonInModal);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRoleCreatedSuccessfully() {
        try {
            Assert.assertTrue("Role was not created successfully!", elementUtils.isElementDisplayed(successMessage));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isNewRoleDisplayedInList(String newRoleName) {
        try {
            boolean found = false;
            for (WebElement role : roleItems) {
                if (role.getText().equalsIgnoreCase(newRoleName)) {
                    found = true;
                    break;
                }
            }
            Assert.assertTrue("New role " + newRoleName + " is not displayed in the roles list!", found);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isModalClosed() {
        try {
            Assert.assertFalse("Modal is still open!", elementUtils.isElementDisplayed(modal));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clicksOnEditIconForExistingRole() {
        try {
            elementUtils.clickElement(editIcon);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void modifyRoleDetails(String newRoleName, String newDescription) {
        enterRoleName(newRoleName);
        enterRoleDescription(newDescription);
    }

    public void clicksOnSaveButton() {
        try {
            elementUtils.clickElement(saveButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRoleUpdatedSuccessfully(String updatedRoleName) {
        try {
            boolean found = false;
            for (WebElement role : roleItems) {
                if (role.getText().equalsIgnoreCase(updatedRoleName)) {
                    found = true;
                    break;
                }
            }
            Assert.assertTrue("Role was not updated successfully!", found);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void verifyUpdatedDetailsInList(String updatedRoleName) {
        // Implement logic to verify that the updated role details are reflected correctly in the list
    }

    public void isSuccessMessageDisplayed() {
        try {
            Assert.assertTrue("Success message is not displayed!", elementUtils.isElementDisplayed(successMessage));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void locateInactiveRole() {
        // Logic to locate an inactive role in the list
    }

    public void clicksOnToggleToActivateRole() {
        try {
            elementUtils.clickElement(toggleButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRoleStatusActive() {
        // Logic to check if the role status is active
    }

    public void isUpdatedStatusVisible() {
        // Logic to check if the updated status is visible in the roles list
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void isStatusActiveAfterRefresh() {
        // Logic to check if status remains active after refresh
    }

    public void locateActiveRole() {
        // Logic to locate an active role in the list
    }

    public void clicksOnToggleToDeactivateRole() {
        try {
            elementUtils.clickElement(toggleButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRoleStatusInactive() {
        // Logic to check if the role status is inactive
    }

    public void isStatusInactiveAfterRefresh() {
        // Logic to check if the status remains inactive after refresh
    }

    public void clicksOnCancelButtonInModal() {
        // Logic to click the cancel button in modal
    }

    public void isModalClosedWithoutSaving() {
        // Logic to check if the modal closes without saving
    }

    public void isRolesListUnchanged() {
        // Logic to check if the roles list remains unchanged
    }

    public void arePaginationControlsVisible() {
        try {
            Assert.assertTrue("Pagination controls are not visible!", elementUtils.isElementDisplayed(paginationControls));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clicksOnNextPageButton() {
        // Logic to click on the next page button
    }

    public void isCorrectRolesDisplayedForSelectedPage() {
        // Logic to check if the correct roles are displayed for the selected page
    }

    public void arePaginationControlsFunctioningCorrectly() {
        // Logic to check if pagination controls function correctly
    }

    public void clicksOnPreviousPageButton() {
        // Logic to click on the previous page button
    }

    public void clicksOnColumnHeaderToSort(String columnName) {
        // Logic to click on column header to sort
    }

    public void isRolesListSortedBy(String columnName) {
        // Logic to check if roles list is sorted by the given column
    }

    public void makeChangeToRole() {
        // Logic for making a change to a role
    }

    public void isLatestDataDisplayed() {
        // Logic to check if the latest data reflecting all changes made
    }
}