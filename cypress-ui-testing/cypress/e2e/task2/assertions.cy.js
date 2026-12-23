
describe("Task 2 - Assertions, Aliases and Commands", () => {

  // beforeEach runs before every test
  beforeEach(() => {
    cy.visit("/");
  });

  // Test 1: Visibility assertion
  it("Should verify login button is visible", () => {
    cy.get("#login-button")
      .should("be.visible");
  });

  // Test 2: Text assertion
  it("Should verify Products heading text", () => {
    cy.login();

    cy.get(".title")
      .should("have.text", "Products");
  });

  // Test 3: Attribute assertion
  it("Should verify password input attribute", () => {
    cy.get("#password")
      .should("have.attr", "type", "password");
  });

  // Test 4: Negative assertion
  it("Should verify cart is absent before login", () => {
    cy.get(".shopping_cart_link")
      .should("not.exist");
  });

  // Test 5: Alias practice
  it("Should reuse username input using alias", () => {
    cy.get("#user-name").as("usernameField");

    cy.get("@usernameField")
      .type("standard_user");

    cy.get("@usernameField")
      .should("have.value", "standard_user");
  });

  // Test 6: Custom command
  it("Should login using custom command", () => {
    cy.login();

    cy.get(".inventory_list")
      .should("be.visible");
  });

});
