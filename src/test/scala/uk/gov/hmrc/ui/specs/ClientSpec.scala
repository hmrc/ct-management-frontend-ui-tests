/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.specs

import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.verbs.ShouldVerb
import org.scalatest.{BeforeAndAfterAll, BeforeAndAfterEach, GivenWhenThen}
import uk.gov.hmrc.selenium.webdriver.{Browser, ScreenshotOnFailure}
import uk.gov.hmrc.ui.*
import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.pages.HomeScreen
import uk.gov.hmrc.ui.pages.client.*
import uk.gov.hmrc.ui.tags.*
import uk.gov.hmrc.ui.util.Users.LoginTypes.HASDIRECT
import uk.gov.hmrc.ui.util.Users.UserTypes.Agent_Trust

class ClientSpec
    extends AnyFeatureSpec
    with BaseSpec
    with GivenWhenThen
    with ShouldVerb
    with BeforeAndAfterAll
    with BeforeAndAfterEach
    with Browser
    with ScreenshotOnFailure {
  Feature("Current Client Journey") {

    Scenario(
      "client Journey",
      clientAgent
    ) {

      Given("the user logs in through the Authority Wizard page as agent")
      AuthWizard.loginAgent(
        HASDIRECT,
        Agent_Trust
      )
      When("the user clicks on view clients from home page")
      HomeScreen.clickLinkByHref(HomeScreen.viewClients)
      HomeScreen.clickLinkByHref(HomeScreen.clickClient)

      // When("the user navigates to the View Clients page")
      // The user searches for clients
      // User clicks on search to get search results
      // User clicks on edit link
      Then("User navigated to What is your client reference page")
      WhatIsYourClientReference.navigateToPage(WhatIsYourClientReference.pageUrl)
      WhatIsYourClientReference.verifyPageTitle(WhatIsYourClientReference.pageTitle)
      WhatIsYourClientReference.enterClientReference("Ct-160-xyz")
      WhatIsYourClientReference.saveAndContinue()

      And("The user is navigated to confirm client reference page")
      ConfirmClientReference.verifyPageTitle(ConfirmClientReference.pageTitle)
      ConfirmClientReference.saveAndContinue()
      Then("User navigated to client reference updated screen")
      ClientReferenceUpdated.verifyPageTitle(ClientReferenceUpdated.pageTitle)

      // User navigates to client reference deletion confirmation screen for a client
      Then("User navigated to client reference deleted confirmation screen page")
      ClientReferenceDeletedConfirmation.navigateToPage(ClientReferenceDeletedConfirmation.pageUrl)
      ClientReferenceDeletedConfirmation.verifyPageTitle(ClientReferenceDeletedConfirmation.pageTitle)
      // User clicks on delete button for a client
      // User selects yes radio button
      Then("User navigated to client delete confirmation screen page")
      ClientDeleteConfirmation.navigateToPage(ClientDeleteConfirmation.pageUrl)
      ClientDeleteConfirmation.verifyPageTitle(ClientDeleteConfirmation.pageTitle)
    }
  }
}
