import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import truetest.second_env.custom.TrueTestScripts


'Initialize test session: Open browser and set view port'

@com.kms.katalon.core.annotation.SetUp
def setup() {
	WebUI.openBrowser('')
	WebUI.setViewPortSize(1632, 940)
	//WebUI.maximizeWindow()
}

"Step 1: Navigate to https://ecom-react-clone-eight.vercel.app/playground"

TrueTestScripts.navigate("/playground")

"Step 2: Click on span setText"

TrueTestScripts.click(findTestObject('AI-Generated/second-env/Page_playground/span_setText'))

"Step 3: Click on h2 testAutomation (writeTestCases)"

// Bind values to the variables in the locators of "AI-Generated/second-env/Dynamic Objects/Page_playground/h2_testAutomation"
TrueTestScripts.click(findTestObject('AI-Generated/second-env/Dynamic Objects/Page_playground/h2_testAutomation', ['h2_testAutomation_InternalRoleHeadingName_1': h2_testAutomation_InternalRoleHeadingName, 'h2_testAutomation_css_value_1': h2_testAutomation_css_value]))

"Step 4: Click on h2 testAutomation (automateInKatalonStudio)"

// Bind values to the variables in the locators of "AI-Generated/second-env/Dynamic Objects/Page_playground/h2_testAutomation"
TrueTestScripts.click(findTestObject('AI-Generated/second-env/Dynamic Objects/Page_playground/h2_testAutomation', ['h2_testAutomation_InternalRoleHeadingName_1': h2_testAutomation_InternalRoleHeadingName_1, 'h2_testAutomation_css_value_1': h2_testAutomation_css_value_1]))

"Step 5: Click on div generateTraffic"

TrueTestScripts.click(findTestObject('AI-Generated/second-env/Page_playground/div_generateTraffic'))

"Step 6: Click on div compareGeneratedCases"

TrueTestScripts.click(findTestObject('AI-Generated/second-env/Page_playground/div_compareGeneratedCases'))

"Step 7: Click on link startPracticing -> Navigate to page '/playground/forms'"

TrueTestScripts.click(findTestObject('AI-Generated/second-env/Page_playground/link_startPracticing'))

"Step 8: Click on input fullName"

TrueTestScripts.click(findTestObject('AI-Generated/second-env/Page_playground_forms/input_fullName'))

"Step 9: Click on div fullNameField -> Navigate to page ''"

TrueTestScripts.click(findTestObject('AI-Generated/second-env/Page_playground_forms/div_fullNameField'))

"Step 10: Take full page screenshot as checkpoint"

WebUI.takeFullPageScreenshotAsCheckpoint('TC1-Explore playground text and traffic comparison tools_visual_checkpoint')

'Terminate test session: Close browser'

@com.kms.katalon.core.annotation.TearDown
def teardown() {
	WebUI.closeBrowser()
}