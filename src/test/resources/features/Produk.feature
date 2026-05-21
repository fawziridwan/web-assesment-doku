Feature: Validate List Product on Doku

  @test
  Scenario: Validate user able to see List Product on Terima Pembayaran
    Given the user in homepage
    When user clicked menu product
    Then I should see menu Terima Pembayaran
    And I clicked menu Terima Pembayaran
    Then I should see headline Payment Gateway