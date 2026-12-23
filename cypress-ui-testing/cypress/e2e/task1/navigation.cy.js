
describe("Task 1 - Navigation Tests", () => {

  // Test 1: Navigate using menu link
  it("Should navigate using All Items menu", () => {
    cy.visit("/");

    cy.login();

    // Open cart
    cy.get(".shopping_cart_link").click();

    cy.get(".title").should("have.text", "Your Cart");

    // Open sidebar menu
    cy.get("#react-burger-menu-btn").click();

    // Click All Items
    cy.get("#inventory_sidebar_link")
      .should("be.visible")
      .click();

    cy.url().should("include", "/inventory.html");

    cy.get(".title").should("have.text", "Products");
  });

  // Test 2: Navigate between two pages
  it("Should visit Products and Cart pages", () => {
    cy.visit("/");

    cy.login();

    // Products page
    cy.get(".title").should("have.text", "Products");

    // Cart page
    cy.get(".shopping_cart_link").click();

    cy.url().should("include", "/cart.html");

    cy.get(".title").should("have.text", "Your Cart");
  });

});
