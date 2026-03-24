import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_Username_username'), 'Admin')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_OrangeHRM/input_Password_password'), 'hUKwJTbofgPU9eVlw/CnDQ==')

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_Login'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/amenuAdmin'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_Add_admin'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/iRole'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/div_Admin'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/istatus'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/div_Enabled'))

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_kariawan'),'manda user')

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/div_Employee Name'))

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_Username_admin'),'kamell')

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_Password_admin'),'ajunn123')

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_Confirm Password_admojn'),'ajunn123')

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_SaveAdmin'))

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_Username_sistem'),'kamell')

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/i_user Role_sistem'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/div_Admin_sistem'))

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_karyawan name_sistem'),'manda user')

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/i_nama_karyawan clik'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/i_status_sistem'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/div_Enabled_sistem'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_Search_sistem'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_Reset_sistem'))



WebUI.closeBrowser()

