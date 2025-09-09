import cypress, { defineConfig } from "cypress";

export default defineConfig({

  reporter: 'cypress-mochawesome-reporter',
  video: true,
  projectId: "f3t19e",
  

 
  watchForFileChanges: false,
  e2e: {
    setupNodeEvents(on, config) {
      
      

      require('cypress-mochawesome-reporter/plugin')(on);  
      // implement node event listeners here
      
    },
  },
});
