
describe("Task 1 - Login Tests", () => {

  it("Login with valid credentials", () => {
    cy.visit("/");

    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });

  it("Shows error for incorrect password", () => {
    cy.visit("/");

    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("wrongpassword");
    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain", "Username and password");
  });

  it("Shows error when fields are empty", () => {
    cy.visit("/");

    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain", "Username is required");
  });

});
