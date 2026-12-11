// src/tests/bankingApplicationsUtilizeAesEncryption.spec.js
require('dotenv').config();

const { test, expect } = require('@playwright/test');
const BankingApplicationsUtilizeAesEncryptionPage = require('../pages/BankingApplicationsUtilizeAesEncryptionPage');

test.describe('Banking Applications Utilize AES Encryption', () => {

  // ── TYPE A: LOGIN TEST ──
  test('Verify user data is encrypted before being stored', async ({ page }) => {
    const bankingPage = new BankingApplicationsUtilizeAesEncryptionPage(page);
    await bankingPage.navigate(process.env.BASE_URL);
    await bankingPage.goToSignin();
    await bankingPage.enterEmail('krishna@gmail.com'); // literal from Excel Test data
    await bankingPage.enterPassword('SecurePassword123'); // literal from Excel Test data
    await bankingPage.clickLogin();
    await bankingPage.verifyDashboard();
    await bankingPage.waitForNetworkIdle();
    await bankingPage.navigateToUserProfile();
    await bankingPage.enterPersonalInformation('krishna', '123 Main St, Anytown, USA', '9876543210');
    await bankingPage.clickSave();
    // Add database verification steps here
  });

  // ── TYPE B: IN-APP TEST ──
  test('Verify transaction data is encrypted when a user initiates a transaction', async ({ page }) => {
    const bankingPage = new BankingApplicationsUtilizeAesEncryptionPage(page);
    await bankingPage.navigate(process.env.BASE_URL);
    await bankingPage.goToSignin();
    await bankingPage.enterEmail(process.env.EMAIL);
    await bankingPage.enterPassword(process.env.PASSWORD);
    await bankingPage.clickLogin();
    await bankingPage.verifyDashboard();
    await bankingPage.waitForNetworkIdle();
    await bankingPage.navigateToTransferFunds();
    await bankingPage.enterTransferDetails('100', 'recipient_account');
    await bankingPage.clickSubmit();
    // Add database verification steps here
  });

  // ── TYPE B: IN-APP TEST ──
  test('Verify sensitive user settings are encrypted when saved', async ({ page }) => {
    const bankingPage = new BankingApplicationsUtilizeAesEncryptionPage(page);
    await bankingPage.navigate(process.env.BASE_URL);
    await bankingPage.goToSignin();
    await bankingPage.enterEmail(process.env.EMAIL);
    await bankingPage.enterPassword(process.env.PASSWORD);
    await bankingPage.clickLogin();
    await bankingPage.verifyDashboard();
    await bankingPage.waitForNetworkIdle();
    await bankingPage.navigateToSecuritySettings();
    await bankingPage.enterSecurityQuestions('What is your pet\'s name?', 'Fluffy');
    await bankingPage.changePassword('NewSecurePassword123');
    await bankingPage.clickUpdate();
    // Add database verification steps here
  });

  // ── TYPE B: IN-APP TEST ──
  test('Verify user can retrieve their encrypted data and it is decrypted correctly', async ({ page }) => {
    const bankingPage = new BankingApplicationsUtilizeAesEncryptionPage(page);
    await bankingPage.navigate(process.env.BASE_URL);
    await bankingPage.goToSignin();
    await bankingPage.enterEmail(process.env.EMAIL);
    await bankingPage.enterPassword(process.env.PASSWORD);
    await bankingPage.clickLogin();
    await bankingPage.verifyDashboard();
    await bankingPage.waitForNetworkIdle();
    await bankingPage.navigateToUserProfile();
    await bankingPage.clickViewProfile(); // Assuming this method exists
    // Add database verification steps here
  });

  // ── TYPE B: IN-APP TEST ──
  test('Verify batch data uploaded by the user is encrypted before being stored', async ({ page }) => {
    const bankingPage = new BankingApplicationsUtilizeAesEncryptionPage(page);
    await bankingPage.navigate(process.env.BASE_URL);
    await bankingPage.goToSignin();
    await bankingPage.enterEmail(process.env.EMAIL);
    await bankingPage.enterPassword(process.env.PASSWORD);
    await bankingPage.clickLogin();
    await bankingPage.verifyDashboard();
    await bankingPage.waitForNetworkIdle();
    await bankingPage.navigateToBatchUpload();
    await bankingPage.selectBatchFile('path/to/batch_data.csv'); // Adjust path as necessary
    await bankingPage.clickUpload(); // Assuming this method exists
    // Add database verification steps here
  });

  // ── TYPE B: IN-APP TEST ──
  test('Verify user feedback is encrypted before being stored', async ({ page }) => {
    const bankingPage = new BankingApplicationsUtilizeAesEncryptionPage(page);
    await bankingPage.navigate(process.env.BASE_URL);
    await bankingPage.goToSignin();
    await bankingPage.enterEmail(process.env.EMAIL);
    await bankingPage.enterPassword(process.env.PASSWORD);
    await bankingPage.clickLogin();
    await bankingPage.verifyDashboard();
    await bankingPage.waitForNetworkIdle();
    await bankingPage.navigateToFeedback();
    await bankingPage.enterFeedback('This application is great! I love using it for my banking needs.');
    await bankingPage.clickSubmit();
    // Add database verification steps here
  });

  // ── TYPE B: IN-APP TEST ──
  test('Verify account statements are encrypted before being stored', async ({ page }) => {
    const bankingPage = new BankingApplicationsUtilizeAesEncryptionPage(page);
    await bankingPage.navigate(process.env.BASE_URL);
    await bankingPage.goToSignin();
    await bankingPage.enterEmail(process.env.EMAIL);
    await bankingPage.enterPassword(process.env.PASSWORD);
    await bankingPage.clickLogin();
    await bankingPage.verifyDashboard();
    await bankingPage.waitForNetworkIdle();
    await bankingPage.navigateToAccountStatements();
    await bankingPage.generateAccountStatement();
    // Add database verification steps here
  });

  // ── TYPE B: IN-APP TEST ──
  test('Verify user notifications are encrypted before being stored', async ({ page }) => {
    const bankingPage = new BankingApplicationsUtilizeAesEncryptionPage(page);
    await bankingPage.navigate(process.env.BASE_URL);
    await bankingPage.goToSignin();
    await bankingPage.enterEmail(process.env.EMAIL);
    await bankingPage.enterPassword(process.env.PASSWORD);
    await bankingPage.clickLogin();
    await bankingPage.verifyDashboard();
    await bankingPage.waitForNetworkIdle();
    await bankingPage.navigateToNotifications();
    // Assuming a notification is triggered automatically
    // Add database verification steps here
  });

});