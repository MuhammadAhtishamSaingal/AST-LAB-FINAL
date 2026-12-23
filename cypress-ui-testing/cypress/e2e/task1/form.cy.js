
describe("Task 1 - Checkout Form Test", () => {

  it("Should submit checkout information", () => {
    cy.visit("/");

    cy.login();

    // Add product
    cy.get("#add-to-cart-sauce-labs-backpack").click();

    // Open cart
    cy.get(".shopping_cart_link").click();

    // Click Checkout
    cy.get("#checkout").click();

    // Fill form
    cy.get("#first-name").type("Ali");
    cy.get("#last-name").type("Khan");
    cy.get("#postal-code").type("54000");

    // Submit form
    cy.get("#continue").click();

    // Verify submission
    cy.url().should("include", "/checkout-step-two.html");

    cy.get(".title")
      .should("have.text", "Checkout: Overview");
  });

});
