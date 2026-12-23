
describe('AST Final Lab - SauceDemo UI Tests', () => {

  // =========================================
  // TESTS 1-3: LOGIN
  // =========================================

  describe('Login functionality', () => {

    beforeEach(() => {
      cy.visit('/');
    });

    it('Test 1: Logs in with valid credentials', () => {
      cy.get('[data-test="username"]')
        .should('be.visible')
        .type('standard_user');

      cy.get('[data-test="password"]')
        .type('secret_sauce');

      cy.get('[data-test="login-button"]')
        .should('be.visible')
        .click();

      cy.url().should('include', '/inventory.html');

      cy.get('[data-test="title"]')
        .should('contain.text', 'Products');
    });

    it('Test 2: Rejects an incorrect password', () => {
      cy.get('[data-test="username"]')
        .type('standard_user');

      cy.get('[data-test="password"]')
        .type('incorrect_password');

      cy.get('[data-test="login-button"]')
        .click();

      cy.get('[data-test="error"]')
        .should('be.visible')
        .and('contain.text', 'Username and password do not match');

      cy.url().should('not.include', '/inventory.html');
    });

    it('Test 3: Rejects empty login credentials', () => {
      cy.get('[data-test="username"]')
        .should('have.value', '');

      cy.get('[data-test="password"]')
        .should('have.value', '');

      cy.get('[data-test="login-button"]')
        .click();

      cy.get('[data-test="error"]')
        .should('be.visible')
        .and('contain.text', 'Username is required');
    });

  });

  // =========================================
  // TESTS 4-5: NAVIGATION
  // =========================================

  describe('Website navigation', () => {

    beforeEach(() => {
      cy.login();
    });

    it('Test 4: Navigates from products to cart', () => {
      cy.addBackpackToCart();

      cy.get('[data-test="shopping-cart-link"]')
        .should('be.visible')
        .click();

      cy.url().should('include', '/cart.html');

      cy.get('[data-test="inventory-item-name"]')
        .should('contain.text', 'Sauce Labs Backpack');
    });

    it('Test 5: Opens product details from inventory', () => {
      cy.get('[data-test="inventory-item-name"]')
        .contains('Sauce Labs Backpack')
        .should('be.visible')
        .click();

      cy.url().should('include', '/inventory-item.html');

      cy.get('[data-test="inventory-item-name"]')
        .should('contain.text', 'Sauce Labs Backpack');

      cy.get('[data-test="back-to-products"]')
        .should('be.visible')
        .click();

      cy.url().should('include', '/inventory.html');
    });

  });

  // =========================================
  // TEST 6: CHECKOUT FORM
  // =========================================

  describe('Checkout information form', () => {

    beforeEach(() => {
      cy.login();
      cy.addBackpackToCart();
      cy.get('[data-test="shopping-cart-link"]').click();
      cy.get('[data-test="checkout"]').click();
    });

    it('Test 6: Fills and submits the checkout form', () => {
      cy.url().should('include', '/checkout-step-one.html');

      cy.get('[data-test="firstName"]')
        .should('have.attr', 'placeholder', 'First Name')
        .type('Test');

      cy.get('[data-test="lastName"]')
        .should('be.visible')
        .type('Student');

      cy.get('[data-test="postalCode"]')
        .type('54000')
        .as('postalCodeInput');

      cy.get('@postalCodeInput')
        .should('have.value', '54000');

      cy.get('[data-test="continue"]')
        .click();

      cy.url().should('include', '/checkout-step-two.html');

      cy.get('[data-test="title"]')
        .should('contain.text', 'Checkout: Overview');
    });

  });

});
