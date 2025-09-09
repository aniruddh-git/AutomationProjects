import neatCsv from "neat-csv"
import { SignUpUser } from "../Pages/SignUp"



describe('Checking the SignUp functionality', () => {

    var signUp = new SignUpUser();
    var firstName: any;
    var lastName: any;
    var email: any;
    var password: any;



    it('should be able to signup user with valid data', () => {

        //base url to visit
        signUp.visit();

        //using neat-csv to extract data from csv file in fixtures folder
        cy.fixture('signupData')
            .then(neatCsv)
            .then((user) => {

                //iterate through the array
                user.forEach((eachObject: any) => {

                    firstName = eachObject.firstName;
                    lastName = eachObject.lastName;
                    email = eachObject.email;
                    password = eachObject.password;
                    
                })

                //login / signup icon in main page or home page
                signUp.elements.signUpLogo().should('be.visible')
                signUp.goToSignUpPage();

                //create new account button
                signUp.elements.newAccountLink().should('exist')
                signUp.clickCreateNewAccount();

                //Before Input
                signUp.elements.userFirstName().should('be.visible').and('have.attr', 'placeholder', 'First name')
                signUp.elements.userSecondName().should('be.visible').and('have.attr', 'placeholder', 'Last name')
                signUp.elements.userEmail().should('be.visible').and('have.attr', 'placeholder', 'Email')
                signUp.elements.userPassword().should('be.visible').and('have.attr', 'placeholder', 'Password')

                //Fill the data using fillRegistrationForm function
                signUp.fillRegistrationForm(firstName, lastName, email, password)

                //After Input
                signUp.elements.userFirstName().should('have.value', firstName)
                signUp.elements.userSecondName().should('have.value', lastName)
                signUp.elements.userEmail().should('have.value', email)
                signUp.elements.userPassword().should('have.value', password)
                                 

                //Register button
                signUp.elements.registrationButton().should('exist').and('be.enabled')
                signUp.submitRegistrationButton();

                //test

                cy.wait(4000);
                cy.login(email, password);
                

            })

    })
})

