export class SignUpUser{

    //ELEMENTS
    elements = {

        signUpLogo : () => cy.get('.Header__Icon.hidden-phone'),
        newAccountLink : () => cy.get('#customer_login > .Form__Hint > .Link'),
        userFirstName : () => cy.get(':nth-child(5) > .Form__Input'),
        userSecondName : () => cy.get(':nth-child(6) > .Form__Input'),
        userEmail : () => cy.get(':nth-child(7) > .Form__Input'),
        userPassword : () => cy.get(':nth-child(8) > .Form__Input'),
        registrationButton : () => cy.get('#create_customer > .Form__Submit'),
        userAccountName : () => cy.get('.SectionHeader__Heading')

    }

    // ACTIONS

    visit(){
        cy.visit("https://shopthearena.com/")
    }

    goToSignUpPage(){
        this.elements.signUpLogo().click()
    }

    clickCreateNewAccount(){
        this.elements.newAccountLink().click();
    }

    fillRegistrationForm(firstName:any, lastName:any, email:any, password:any){

        this.elements.userFirstName().clear().type(firstName)
        this.elements.userSecondName().clear().type(lastName)
        this.elements.userEmail().clear().type(email)
        this.elements.userPassword().clear().type(password)

    }

    submitRegistrationButton(){
        this.elements.registrationButton().click()
    }



}