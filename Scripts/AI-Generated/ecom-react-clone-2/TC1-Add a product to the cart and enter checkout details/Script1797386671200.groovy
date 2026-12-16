import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import truetest.ecom_react_clone_2.custom.TrueTestScripts


'Initialize test session: Open browser and set view port'

@com.kms.katalon.core.annotation.SetUp
def setup() {
	WebUI.openBrowser('')
	WebUI.setViewPortSize(1200, 863)
	//WebUI.maximizeWindow()
}

"Step 1: Navigate to https://ecom-react-clone-eight.vercel.app/login"

TrueTestScripts.navigate("/login")

"Step 2: Login into Application"

TrueTestScripts.login()

"Step 3: Navigate to https://ecom-react-clone-eight.vercel.app"

TrueTestScripts.navigate("/")

"Step 4: Click on link products -> Navigate to page '/product'"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_home/link_products'))

"Step 5: Click on link buyNow -> Navigate to page '/product/*'"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_product/link_buyNow'))

"Step 6: Click on button addToCart"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_product/button_addToCart'))

"Step 7: Click on link goToCart -> Navigate to page '/cart'"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_product/link_goToCart'))

"Step 8: Click on link goToCheckout -> Navigate to page '/checkout'"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_cart/link_goToCheckout'))

"Step 9: Click on input firstName"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_firstName'))

"Step 10: Enter input value in input firstName"

TrueTestScripts.setText(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_firstName'), input_firstName)

"Step 11: Click on input lastName"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_lastName'))

"Step 12: Enter input value in input lastName"

TrueTestScripts.setText(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_lastName'), input_lastName)

"Step 13: Click on input email"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_email'))

"Step 14: Click on input address"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_address'))

"Step 15: Enter input value in input address"

TrueTestScripts.setText(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_address'), input_address)

"Step 16: Select option with input value from select country"

TrueTestScripts.selectOption(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/select_country'), select_country, "label", true)

"Step 17: Select option with input value from select state"

TrueTestScripts.selectOption(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/select_state'), select_state, "label", true)

"Step 18: Click on input zip"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_zip'))

"Step 19: Enter input value in input zip"

TrueTestScripts.setText(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_zip'), input_zip)

"Step 20: Click on input nameOnCard"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_nameOnCard'))

"Step 21: Enter input value in input nameOnCard"

TrueTestScripts.setText(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_nameOnCard'), input_nameOnCard)

"Step 22: Click on input creditCardNumber"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_creditCardNumber'))

"Step 23: Enter input value in input creditCardNumber"

TrueTestScripts.setText(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_creditCardNumber'), input_creditCardNumber)

"Step 24: Click on input expiration"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_expiration'))

"Step 25: Enter input value in input expiration"

TrueTestScripts.setText(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_expiration'), input_expiration)

"Step 26: Click on h4 payment"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/h4_payment'))

"Step 27: Click on input cvv -> Navigate to page ''"

TrueTestScripts.click(findTestObject('AI-Generated/ecom-react-clone-2/Page_checkout/input_cvv'))

"Step 28: Take full page screenshot as checkpoint"

WebUI.takeFullPageScreenshotAsCheckpoint('TC1-Add a product to the cart and enter checkout details_visual_checkpoint')

'Terminate test session: Close browser'

@com.kms.katalon.core.annotation.TearDown
def teardown() {
	WebUI.closeBrowser()
}
// MARKER: sua tay truoc khi regenerate
