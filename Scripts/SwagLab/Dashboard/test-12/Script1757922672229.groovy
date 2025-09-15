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
import org.openqa.selenium.WebElement


//precondition 
WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.saucedemo.com/')

//login
WebUI.verifyElementVisible(findTestObject('SwagLabs/Login/title_login'))

WebUI.setText(findTestObject('SwagLabs/Login/input_username'), 'standard_user')

WebUI.setText(findTestObject('SwagLabs/Login/input_password'), 'secret_sauce')

WebUI.click(findTestObject('SwagLabs/Login/login_button'))

//dashboard --topnavbar
WebUI.verifyElementVisible(findTestObject('SwagLabs/Dashboard/title_swaglabs'))

WebUI.verifyElementVisible(findTestObject('SwagLabs/Dashboard/menu_icon'))

WebUI.verifyElementVisible(findTestObject('SwagLabs/Dashboard/cart_icon'))

WebUI.verifyElementVisible(findTestObject('SwagLabs/Dashboard/subtitle_product'))

WebUI.verifyElementVisible(findTestObject('SwagLabs/Dashboard/filter_icon'))

//dashboard --cek list produk
List<WebElement> products = WebUI.findWebElements(findTestObject('SwagLabs/product/card_product'), 10)
WebUI.comment("jumlah produk pada dashboard: " + products.size())

//dashboard --produk
WebUI.verifyElementVisible(findTestObject('SwagLabs/product/image_product', [('index') : 1]))

WebUI.verifyElementVisible(findTestObject('SwagLabs/product/name_product', [('index') : 1]))

WebUI.verifyElementVisible(findTestObject('SwagLabs/product/description_product', [('index') : 1]))

WebUI.verifyElementVisible(findTestObject('SwagLabs/product/price_product', [('index') : 1]))

WebUI.verifyElementVisible(findTestObject('SwagLabs/product/addToCart_button', [('index') : 1]))

WebUI.closeBrowser()

