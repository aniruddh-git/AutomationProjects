import neatCsv from "neat-csv";
import { Brands } from "../Pages/Brands";

describe('Checking the Brand option functionality of the navbar options', () => {


    var email: any;
    var password: any;


    beforeEach(() => {
        brands.visit();
    })

    let brands = new Brands();


    it('should navigate to Major League Baseball section', () => {
        

        cy.fixture('signupData')
            .then(neatCsv)
            .then((user) => {

                //iterate through the array
                user.forEach((eachObject: any) => {

                    
                    email = eachObject.email;
                    password = eachObject.password;

                })



                cy.url().should('eq', 'https://shopthearena.com/')

                cy.login(email, password);
                cy.wait(5000)

                brands.clickSideNavbar();
                brands.clickOnBrands();
                brands.clickMajorLeagueBaseball();

                brands.elements.newYorkYankees().should('be.visible');
                brands.elements.losAngelesDodgers().should('be.visible');
                brands.elements.bostonRedSox().should('be.visible');
                brands.elements.oacklandAthlectics().should('be.visible');
                brands.elements.allTeams().should('be.visible');

                brands.clickOnAllTeams();
                cy.url().should('contain', 'baseball')

                brands.clickOnCap();
                brands.clickOnCapSize();
                brands.clickOnAddToCart();
                cy.wait(3000)
                brands.clickOnCartIcon();
                cy.wait(3000)

                brands.elements.cartPage().should('be.visible')
                cy.url().should('contain', '/cart')
                

            })

    })

    it('should navigate to NBA section', () => {

        cy.url().should('eq', 'https://shopthearena.com/')

        brands.clickSideNavbar();
        brands.clickOnBrands();
        brands.clickOnNba();

        brands.elements.nbaLeague().should('be.visible')
        brands.elements.losAngelesLakers().should('be.visible')
        brands.elements.chicagoBulls().should('be.visible')
        brands.elements.goldenStateWarriors().should('be.visible')
        brands.elements.allnbaTeams().should('be.visible')

        brands.clickOnAllNbaTeams();
        cy.url().should('contain', 'nba')



    })

    it('should navigate to New Era cap section', () => {

        cy.url().should('eq', 'https://shopthearena.com/')

        brands.clickSideNavbar();
        brands.clickOnBrands();
        brands.clickOnNewEraCaps();

        cy.url().should('contain', 'new-era')

    })

    it('should navigate to Cricket section', () => {

        cy.url().should('eq', 'https://shopthearena.com/')

        brands.clickSideNavbar();
        brands.clickOnBrands();
        brands.clickOnCricket();

        brands.elements.mumbaiIndians().should('be.visible')
        brands.elements.ywcByYuvrajSingh().should('be.visible')
        brands.elements.punjabKings().should('be.visible')
        brands.elements.gujratTitansxKgl().should('be.visible')

        brands.clickOnMumbaiIndians()
        cy.url().should('contain', 'mumbai-indians')

    })

    it('should navigate to Domestic football section', () => {


        cy.url().should('eq', 'https://shopthearena.com/')

        brands.clickSideNavbar();
        brands.clickOnBrands();
        brands.clickOnDomesticFootball();

        brands.elements.atkMohunBagan().should('be.visible');
        brands.elements.bengaluruFc().should('be.visible');
        brands.elements.chennaiyanFc().should('be.visible');

        brands.clickOnBengaluruFc()
        cy.url().should('contain', 'bengaluru-fc')


    })

    it('should navigate to International Football section', () => {


        cy.url().should('eq', 'https://shopthearena.com/')

        brands.clickSideNavbar();
        brands.clickOnBrands();
        brands.clickOnInternationalFootball();

        brands.elements.fcBarcelona().should('be.visible')
        brands.elements.juventusFc().should('be.visible')
        brands.elements.manchesterCityFc().should('be.visible')
        brands.elements.manchesterUnitedFc().should('be.visible')
        brands.elements.parisSaintGerman().should('be.visible')

        brands.clickOnFcBarcelona()
        cy.url().should('contain', 'fc-barcelona')
    })

    it('should navigate to NFL section', () => {



        cy.url().should('eq', 'https://shopthearena.com/')

        brands.clickSideNavbar();
        brands.clickOnBrands();
        brands.clickOnNFL();

        cy.url().should('contain', 'national-football-league')


    })

    it('should navigate to Movies and TV shows section', () => {

        cy.url().should('eq', 'https://shopthearena.com/')

        brands.clickSideNavbar();
        brands.clickOnBrands();
        brands.clickOnMoviesAndTvShows();

        brands.elements.topgun().should('be.visible')
        brands.elements.creed().should('be.visible')
        brands.elements.transformers().should('be.visible')

        brands.clickOnTopGun()
        cy.url().should('contain', 'top-gun')

    })

    it('should navigate to Other section', () => {

        cy.url().should('eq', 'https://shopthearena.com/')

        brands.clickSideNavbar();
        brands.clickOnBrands();
        brands.clickOnOther();

        brands.elements.motoGp().should('be.visible')
        brands.elements.jsw().should('be.visible')

        brands.clickOnJsw()
        cy.url().should('include', 'collections/jsw')

    })
})