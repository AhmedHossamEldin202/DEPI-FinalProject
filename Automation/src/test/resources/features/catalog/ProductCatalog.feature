Feature: Product Catalog - Filtering and Sorting

  Background:
    Given I am on the catalog page

  @TC_CAT_001     @test
  Scenario: Default catalog displays all devices
    Then 25 product cards should be displayed
    And the banner should show 25 products found
    And every product card should show complete details

  @TC_CAT_002 @TC_CAT_003 @TC_CAT_010 @TC_CAT_011     @test

  Scenario Outline: Single vendor filter shows the correct subset
    When I select vendor "<vendor>"
    Then the banner should show <count> products found
    And <count> product cards should be displayed
    And all displayed products should belong to "<vendor>"

    Examples:
      | vendor  | count |
      | Apple   | 9     |
      | Samsung | 7     |
      | Google  | 3     |
      | OnePlus | 6     |

  @TC_CAT_004     @test
  Scenario: Multi-vendor filter uses OR logic
    When I select vendor "Apple"
    And I select vendor "Google"
    Then the banner should show 12 products found
    And all displayed products should belong to "Apple,Google"
    When I deselect vendor "Apple"
    Then the banner should show 3 products found

  @TC_CAT_005     @test
  Scenario: Deselecting a filter restores the full catalog
    When I select vendor "Apple"
    And I deselect vendor "Apple"
    Then the banner should show 25 products found
    And 25 product cards should be displayed

  @TC_CAT_006     @test
  Scenario: Banner count always matches visible cards
    When I select vendor "Samsung"
    Then the banner count should equal the visible cards count
    When I select vendor "Google"
    Then the banner count should equal the visible cards count

  @TC_CAT_007      @test
  Scenario: Sort lowest to highest
    When I sort by "Lowest to highest"
    Then products should be sorted by price ascending
    And the banner should show 25 products found

  @TC_CAT_008      @test
  Scenario: Sort highest to lowest
    When I sort by "Highest to lowest"
    Then products should be sorted by price descending
    And the banner should show 25 products found

  @TC_CAT_009      @test
  Scenario: Vendor filter combined with sorting
    When I select vendor "Samsung"
    And I sort by "Lowest to highest"
    Then products should be sorted by price ascending
    When I deselect vendor "Samsung"
    Then 25 product cards should be displayed
    And products should be sorted by price ascending

  @TC_CAT_012      @test
  Scenario: Selecting all four vendors shows the full catalog
    When I select vendor "Apple"
    And I select vendor "Samsung"
    And I select vendor "Google"
    And I select vendor "OnePlus"
    Then the banner should show 25 products found
    And 25 product cards should be displayed
    And there should be no duplicate products

  @TC_CAT_013       @test
  Scenario: Sort order is preserved when changing filters
    When I sort by "Lowest to highest"
    And I select vendor "Apple"
    And I select vendor "Google"
    Then the sort dropdown should show "Lowest to highest"
    And products should be sorted by price ascending

  @TC_CAT_014       @test
  Scenario: Card details remain correct after filter and sort
    When I select vendor "Samsung"
    And I sort by "Lowest to highest"
    Then every product card should show complete details