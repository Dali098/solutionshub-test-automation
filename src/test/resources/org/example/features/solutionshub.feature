Feature: SolutionsHub stable tests

  Scenario: Open homepage
    Given the user opens the "https://solutionshub.epam.com/" page
    Then the page should open successfully

  Scenario: Verify homepage title
    Given the user opens the "https://solutionshub.epam.com/" page
    Then the page title should not be empty

  Scenario: Verify navigation menu visible
    Given the user opens the "https://solutionshub.epam.com/" page
    Then the header navigation should be visible

  Scenario: Open Solutions page
    Given the user opens the "https://solutionshub.epam.com/catalog" page
    Then the page for "Solutions" should be displayed

  Scenario: Verify Solutions title
    Given the user opens the "https://solutionshub.epam.com/catalog" page
    Then the page title should not be empty

  Scenario: Open Blog page
    Given the user opens the "https://solutionshub.epam.com/blog" page
    Then the page for "Blog" should be displayed

  Scenario: Verify Blog title
    Given the user opens the "https://solutionshub.epam.com/blog" page
    Then the page title should not be empty

  Scenario: Open About page
    Given the user opens the "https://solutionshub.epam.com/about" page
    Then the page for "About" should be displayed

  Scenario: Verify About title
    Given the user opens the "https://solutionshub.epam.com/about" page
    Then the page title should not be empty

  Scenario: Reopen homepage
    Given the user opens the "https://solutionshub.epam.com/" page
    Then the page should open successfully