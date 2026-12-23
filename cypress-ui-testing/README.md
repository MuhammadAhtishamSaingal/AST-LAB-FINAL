
# AST Final Lab - Cypress E2E Testing

## Course
Automated Software Testing (CSE482)

## Framework
Cypress with JavaScript

## Website Under Test
https://www.saucedemo.com/

## Task 1 - Functional Testing
- Valid login
- Invalid password
- Empty login fields
- Menu navigation
- Multiple-page navigation
- Checkout form submission

## Task 2 - Cypress Features
- Visibility assertion
- Text assertion
- Attribute assertion
- Negative assertion
- Element alias
- Custom login command
- beforeEach hook

## Installation
npm install

## Open Cypress
npx cypress open

## Run Task 1
npx cypress run --spec "cypress/e2e/task1/*.cy.js"

## Run Task 2
npx cypress run --spec "cypress/e2e/task2/*.cy.js"

## Run All Tests
npx cypress run

## Challenges Faced
One challenge was identifying the correct CSS selectors
for website elements. I used the browser developer tools
to inspect the inputs, buttons and headings. Another
challenge was repeating the login process in different
tests. I solved this by creating a reusable custom login
command in commands.js. This made the test code shorter
and easier to maintain.
