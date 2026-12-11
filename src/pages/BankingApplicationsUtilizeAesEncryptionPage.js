// src/pages/BankingApplicationsUtilizeAesEncryptionPage.js
const { expect } = require('@playwright/test');

class BankingApplicationsUtilizeAesEncryptionPage {
  constructor(page) {
    this.page = page;
  }

  async navigate(url) {
    await this.page.goto(url);
    await this.waitForNetworkIdle();
  }

  async goToSignin() {
    const currentUrl = this.page.url();
    if (currentUrl.includes('signin') || currentUrl.includes('login')) return;

    const getStartedBtn = this.page.locator('button:has-text("Get Started"), a:has-text("Get Started"), [role="button"]:has-text("Get Started")').first();
    await getStartedBtn.waitFor({ state: 'attached', timeout: 15000 });
    await getStartedBtn.scrollIntoViewIfNeeded();
    await getStartedBtn.waitFor({ state: 'visible', timeout: 15000 });
    await getStartedBtn.click();

    const orgBtn = this.page.locator('button:has-text("Continue as Organization"), a:has-text("Continue as Organization")').first();
    try {
      await orgBtn.waitFor({ state: 'attached', timeout: 5000 });
      await orgBtn.scrollIntoViewIfNeeded();
      await orgBtn.waitFor({ state: 'visible', timeout: 5000 });
      await orgBtn.click();
    } catch (_) {
      // "Continue as Organization" step is optional
    }

    await this.page.waitForURL(/signin|login|organization-signup/i, { timeout: 15000 });
    await this.page.waitForLoadState('networkidle');
  }

  async waitForNetworkIdle() {
    await this.page.waitForLoadState('networkidle');
  }

  async enterEmail(email) {
    const el = this.page.locator('input[type="email"], input[name="email"], [placeholder*="email" i]').first();
    await el.waitFor({ state: 'attached', timeout: 15000 });
    await el.scrollIntoViewIfNeeded();
    await el.waitFor({ state: 'visible', timeout: 15000 });
    await el.fill(email);
  }

  async enterPassword(password) {
    const el = this.page.locator('input[type="password"], input[name="password"], [placeholder*="password" i]').first();
    await el.waitFor({ state: 'attached', timeout: 15000 });
    await el.scrollIntoViewIfNeeded();
    await el.waitFor({ state: 'visible', timeout: 15000 });
    await el.fill(password);
  }

  async clickLogin() {
    const btn = this.page.locator('button:has-text("Login"), button:has-text("Sign in"), [type="submit"]').first();
    await btn.waitFor({ state: 'attached', timeout: 15000 });
    await btn.scrollIntoViewIfNeeded();
    await btn.waitFor({ state: 'visible', timeout: 15000 });
    await btn.click();
    await this.waitForNetworkIdle();
  }

  async verifyDashboard() {
    await expect(this.page).toHaveURL(/dashboard|home|recruiter/i, { timeout: 30000 });
  }

  async verifyLoginError() {
    await expect(this.page.locator('*').filter({ hasText: /error|invalid|incorrect|failed|wrong/i }).first())
      .toBeVisible({ timeout: 10000 });
  }

  async navigateToUserProfile() {
    const section = this.page.locator(':has-text("User Profile")').first();
    await section.waitFor({ state: 'attached', timeout: 15000 });
    await section.scrollIntoViewIfNeeded();
    await section.waitFor({ state: 'visible', timeout: 15000 });
    await section.click();
    await this.waitForNetworkIdle();
  }

  async enterPersonalInformation(name, address, phone) {
    await this.page.locator('input[name="name"]').fill(name);
    await this.page.locator('input[name="address"]').fill(address);
    await this.page.locator('input[name="phone"]').fill(phone);
  }

  async clickSave() {
    const btn = this.page.locator('button:has-text("Save")').first();
    await btn.waitFor({ state: 'attached', timeout: 15000 });
    await btn.scrollIntoViewIfNeeded();
    await btn.waitFor({ state: 'visible', timeout: 15000 });
    await btn.click();
    await this.waitForNetworkIdle();
  }

  async navigateToTransferFunds() {
    const section = this.page.locator(':has-text("Transfer Funds")').first();
    await section.waitFor({ state: 'attached', timeout: 15000 });
    await section.scrollIntoViewIfNeeded();
    await section.waitFor({ state: 'visible', timeout: 15000 });
    await section.click();
    await this.waitForNetworkIdle();
  }

  async enterTransferDetails(amount, recipient) {
    await this.page.locator('input[name="amount"]').fill(amount);
    await this.page.locator('input[name="recipient"]').fill(recipient);
  }

  async clickSubmit() {
    const btn = this.page.locator('button:has-text("Submit")').first();
    await btn.waitFor({ state: 'attached', timeout: 15000 });
    await btn.scrollIntoViewIfNeeded();
    await btn.waitFor({ state: 'visible', timeout: 15000 });
    await btn.click();
    await this.waitForNetworkIdle();
  }

  async navigateToSecuritySettings() {
    const section = this.page.locator(':has-text("Security Settings")').first();
    await section.waitFor({ state: 'attached', timeout: 15000 });
    await section.scrollIntoViewIfNeeded();
    await section.waitFor({ state: 'visible', timeout: 15000 });
    await section.click();
    await this.waitForNetworkIdle();
  }

  async enterSecurityQuestions(question, answer) {
    await this.page.locator('input[name="securityQuestion"]').fill(question);
    await this.page.locator('input[name="securityAnswer"]').fill(answer);
  }

  async changePassword(newPassword) {
    await this.page.locator('input[name="newPassword"]').fill(newPassword);
  }

  async clickUpdate() {
    const btn = this.page.locator('button:has-text("Update")').first();
    await btn.waitFor({ state: 'attached', timeout: 15000 });
    await btn.scrollIntoViewIfNeeded();
    await btn.waitFor({ state: 'visible', timeout: 15000 });
    await btn.click();
    await this.waitForNetworkIdle();
  }

  async navigateToBatchUpload() {
    const section = this.page.locator(':has-text("Batch Upload")').first();
    await section.waitFor({ state: 'attached', timeout: 15000 });
    await section.scrollIntoViewIfNeeded();
    await section.waitFor({ state: 'visible', timeout: 15000 });
    await section.click();
    await this.waitForNetworkIdle();
  }

  async selectBatchFile(filePath) {
    const input = this.page.locator('input[type="file"]').first();
    await input.setInputFiles(filePath);
  }

  async navigateToFeedback() {
    const section = this.page.locator(':has-text("Feedback")').first();
    await section.waitFor({ state: 'attached', timeout: 15000 });
    await section.scrollIntoViewIfNeeded();
    await section.waitFor({ state: 'visible', timeout: 15000 });
    await section.click();
    await this.waitForNetworkIdle();
  }

  async enterFeedback(comment) {
    await this.page.locator('textarea[name="feedback"]').fill(comment);
  }

  async navigateToAccountStatements() {
    const section = this.page.locator(':has-text("Account Statements")').first();
    await section.waitFor({ state: 'attached', timeout: 15000 });
    await section.scrollIntoViewIfNeeded();
    await section.waitFor({ state: 'visible', timeout: 15000 });
    await section.click();
    await this.waitForNetworkIdle();
  }

  async generateAccountStatement() {
    const btn = this.page.locator('button:has-text("Generate Statement")').first();
    await btn.waitFor({ state: 'attached', timeout: 15000 });
    await btn.scrollIntoViewIfNeeded();
    await btn.waitFor({ state: 'visible', timeout: 15000 });
    await btn.click();
    await this.waitForNetworkIdle();
  }

  async navigateToNotifications() {
    const section = this.page.locator(':has-text("Notifications")').first();
    await section.waitFor({ state: 'attached', timeout: 15000 });
    await section.scrollIntoViewIfNeeded();
    await section.waitFor({ state: 'visible', timeout: 15000 });
    await section.click();
    await this.waitForNetworkIdle();
  }
}

module.exports = BankingApplicationsUtilizeAesEncryptionPage;