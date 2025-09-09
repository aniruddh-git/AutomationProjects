
import { Login } from "../Pages/Login";


//This block is a TypeScript declaration that extends the global namespace for Cypress. It introduces a new method called login into the Chainable interface. The Chainable interface represents a chain of Cypress commands, and by adding login to it,it will be available as a custom Cypress command throughout the tests.
declare global {
  namespace Cypress {
    interface Chainable {
      login(username: string, password: string): Cypress.Chainable<void>;
    }
  }
}

Cypress.Commands.add('login' as any, (username:any, password:any) => {
  let loginPage = new Login();
  


  //to check if login function is called on login page url  
  cy.url().then((URL)=>{

    if(URL !== loginPage.loginURL)
    loginPage.visit();

  })

  loginPage.elements.userLoginEmail().type(username);
  loginPage.elements.userLoginPassword().type(password);
  loginPage.clickLoginButton();
  
  
});
