Feature: Product Navigation

  Scenario: User navigates through product menu
    Given the user is on the Doku homepage
    When the user hovers over the "Product" menu
    Then the "Accept Payments" submenu should be visible
    And the "Payouts" submenu should be visible
    When the user clicks on the "Accept Payments" submenu
