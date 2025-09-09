export class Brands{

    //url


    elements = {

        navbar : ()=> cy.get('#sidebar_menu > .Header__Icon'),
        brands : ()=> cy.get('#sidebar_menu_brands > .u-h6'),

        majorLeagueBaseball : ()=> cy.get('#sidebar_menu_brands_major-league-baseball > .Collapsible__Button'),
        // under majorLeagues Baseball
        newYorkYankees : ()=> cy.get('#sidebar_menu_brands_major-league-baseball_new-york-yankees > .Link'),
        losAngelesDodgers : ()=> cy.get('#sidebar_menu_brands_major-league-baseball_los-angeles-dodgers > .Link'),
        bostonRedSox : ()=> cy.get('#sidebar_menu_brands_major-league-baseball_boston-red-sox > .Link'),
        oacklandAthlectics : ()=> cy.get('#sidebar_menu_brands_major-league-baseball_oakland-athletics > .Link'),
        allTeams : ()=> cy.get('#sidebar_menu_brands_major-league-baseball_all-teams > .Link'),
        cap : ()=> cy.get(':nth-child(1) > .ProductItem > .ProductItem__Wrapper > .ProductItem__Info > .ProductItem__Title > a'),
        capSize : ()=> cy.get('.SizeSwatch'),
        addToCart : ()=> cy.get('.ProductForm__AddToCart > span'),
        cartIcon : ()=> cy.get('[href="/cart"]'),
        cartPage : ()=> cy.get('.SectionHeader > .SectionHeader__Heading'),

        nba : ()=> cy.get('#sidebar_menu_brands_nba > .Collapsible__Button'),
        //under nba 
        nbaLeague : ()=> cy.get('#sidebar_menu_brands_nba_nba-league > .Link'),
        losAngelesLakers : ()=> cy.get('#sidebar_menu_brands_nba_los-angeles-lakers > .Link'),
        chicagoBulls : ()=> cy.get('#sidebar_menu_brands_nba_chicago-bulls > .Link'),
        goldenStateWarriors : ()=> cy.get('#sidebar_menu_brands_nba_golden-state-warriors > .Link'),
        allnbaTeams : ()=> cy.get('#sidebar_menu_brands_nba_all-teams > .Link'),
        

        newEraCaps : ()=> cy.get('#sidebar_menu_brands_new-era-caps > .Collapsible__Button'),
        
        cricket : ()=> cy.get('#sidebar_menu_brands_cricket > .Collapsible__Button'),
         //under cricket
        mumbaiIndians : ()=> cy.get('#sidebar_menu_brands_cricket_mumbai-indians > .Link'),
        rohitSharmaXnewEra : ()=> cy.get('#sidebar_menu_brands_cricket_rohit-sharma-x-new-era > .Link'),
        ywcByYuvrajSingh : ()=> cy.get('#sidebar_menu_brands_cricket_ywc-by-yuvraj-singh > .Link'),
        punjabKings : ()=> cy.get('#sidebar_menu_brands_cricket_punjab-kings > .Link'),
        gujratTitansxKgl : ()=> cy.get('#sidebar_menu_brands_cricket_gujarat-titans-x-kgl > .Link'),

        domesticFootball : ()=> cy.get('#sidebar_menu_brands_domestic-football > .Collapsible__Button'),
         //under domesticFootball
        atkMohunBagan : ()=> cy.get('#sidebar_menu_brands_domestic-football_atk-mohun-bagan > .Link'),
        bengaluruFc : ()=> cy.get('#sidebar_menu_brands_domestic-football_bengaluru-fc > .Link'),
        chennaiyanFc : ()=> cy.get('#sidebar_menu_brands_domestic-football_chennaiyin-fc > .Link'),


        internationalFootball : ()=> cy.get('#sidebar_menu_brands_international-football > .Collapsible__Button'),
        //under internationalFootbal 
        fcBarcelona : ()=> cy.get('#sidebar_menu_brands_international-football_fc-barcelona > .Link'),
        juventusFc : ()=> cy.get('#sidebar_menu_brands_international-football_juventus-fc > .Link'),
        manchesterCityFc : ()=> cy.get('#sidebar_menu_brands_international-football_manchester-city-fc > .Link'),
        manchesterUnitedFc : ()=> cy.get('#sidebar_menu_brands_international-football_manchester-united-fc > .Link'),
        parisSaintGerman : ()=> cy.get('#sidebar_menu_brands_international-football_paris-saint-germain > .Link'),


        nfl : ()=> cy.get('#sidebar_menu_brands_nfl-national-football-league > .Collapsible__Button'),

        moviesAndTVShows : ()=>cy.get('#sidebar_menu_brands_movies-and-tv-shows > .Collapsible__Button'),
        //undermovies And TV shows
        topgun : ()=> cy.get('#sidebar_menu_brands_movies-and-tv-shows_top-gun'),
        creed : ()=> cy.get('#sidebar_menu_brands_movies-and-tv-shows_creed > .Link'),
        transformers : ()=> cy.get('#sidebar_menu_brands_movies-and-tv-shows_transformers > .Link'),

        other : ()=> cy.get('#sidebar_menu_brands_other > .Collapsible__Button'),
        //under others
        motoGp : ()=> cy.get('#sidebar_menu_brands_other_motogp > .Link'),
        jsw : ()=> cy.get('#sidebar_menu_brands_other_jsw > .Link'),

    }

    //actions

    visit(){
        cy.visit("https://shopthearena.com/")
    }

    clickSideNavbar(){
        this.elements.navbar().click();
    }

    clickOnBrands() {
        this.elements.brands().click();
    }

    clickMajorLeagueBaseball(){
        this.elements.majorLeagueBaseball().click();
    }

    clickOnCap(){
        this.elements.cap().click();
    }

    clickOnCapSize(){
        this.elements.capSize().click()
    }

    clickOnAddToCart(){
        this.elements.addToCart().click()
    }


    clickOnCartIcon(){
        this.elements.cartIcon().click()
    }

    clickOnNba() {
        this.elements.nba().click();
    }

    clickOnNewEraCaps() {
        this.elements.newEraCaps().click();
    }
    
    clickOnCricket() {
        this.elements.cricket().click();
    }

    clickOnDomesticFootball(){
        this.elements.domesticFootball().click();
    }

    clickOnInternationalFootball(){
        this.elements.internationalFootball().click();
    }

    clickOnNFL(){
        this.elements.nfl().click();
    }
    
    clickOnMoviesAndTvShows(){
        this.elements.moviesAndTVShows().click();
    }

    clickOnOther(){
        this.elements.other().click();
    }

    clickOnAllTeams(){
        this.elements.allTeams().click();
    }
    
    clickOnAllNbaTeams(){
        this.elements.allnbaTeams().click();
    }

    clickOnMumbaiIndians(){
        this.elements.mumbaiIndians().click();
    }

    clickOnBengaluruFc(){
        this.elements.bengaluruFc().click();
    }

    clickOnFcBarcelona(){
        this.elements.fcBarcelona().click();
    }

    clickOnTopGun(){
        this.elements.topgun().click();
    }

    clickOnCreed(){
        this.elements.creed().click();
    }

    clickOnJsw(){
        this.elements.jsw().click();
    }




}
    