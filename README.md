# How to Run tests commands
To run all test >>>  mvn test
Run only tests based on tags added >>> mvn test -Dheaded=true -Dcucumber.filter.tags="@checkout"
Run both tags added mvn test -Dcucumber.filter.tags="@smoke and @login"

# headed mode ON
To run with headed mode : mvn test -Dheadless=true 
and specific tests with tags : mvn test -Dcucumber.filter.tags="@smoke" -Dheadless=true

# Opening report after running tests
open target/cucumber-report.html


# Runner folder
Added pom dependency Runner.java and Junit supported plugins 

# 
mvn clean install



const cards = page.locator('.card');

// Only cards that contain a button with "Buy"
const filtered = cards.filter({
  has: page.locator('button:has-text("Buy")')
});