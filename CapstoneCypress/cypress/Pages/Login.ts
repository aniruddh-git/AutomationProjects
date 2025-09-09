import neatCsv from "neat-csv"

export class Login{

    
    loginURL:string = "https://shopthearena.com/account/login?return_url=%2Faccount";
    //Elements
    elements = {

        userLoginEmail : () => cy.get('#customer_login > :nth-child(4) > .Form__Input'),
        userLoginPassword : () => cy.get(':nth-child(5) > .Form__Input'),
        loginButton : () => cy.get('#customer_login > .Form__Submit')
        

    }

    

    //Actions

    visit(){
        cy.visit(this.loginURL)
    }
    

    enterLoginCredentials(){
        cy.fixture('login')
        .then(neatCsv)
        .then((user)=>{
            this.elements.userLoginEmail().type(user[0].email);
            this.elements.userLoginPassword().type(user[0].password);
        })

        
        this.elements.userLoginEmail().type("demo1@g.com")
        this.elements.userLoginPassword().type("admin123")
    }

    clickLoginButton(){
        this.elements.loginButton().click();
    }


}