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
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.AppiumDriver

Mobile.startExistingApplication('com.digitalpro.app')
// == start FLOW 1
// == login craftman
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_NIK'), '990321', 0)
Mobile.hideKeyboard()
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/input_Password'), 10)
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_Password'), '123', 0)
Mobile.hideKeyboard()
Mobile.delay(3)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_Login'), 0)
Mobile.delay(3)
// == masuk ke dashboard
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_search_CariNomorPRO'), '2000780825', 0)
Mobile.hideKeyboard()
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/view_check_alasan_TolakQC'), 0)
Mobile.delay(2)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_cross_alasanTidakLolosQC'), 0)
Mobile.delay(2)
Mobile.hideKeyboard()
// == start memilih button pilih pro
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_PilihPro'), 10)
Mobile.delay(3)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/checkbox_KirimKeQC'), 10)
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_KirimKeQC_pertama'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_KirimKeQC_pertama'), 0)
Mobile.delay(3)
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_KirimKeQC_kedua'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_KirimKeQC_kedua'), 0)
Mobile.delay(3)
// == logout
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_Logout'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_Logout'), 0)
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_ConfirmKeluar'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_ConfirmKeluar'), 0)

// =====================================================================
// FLOW 2 - LOGIN & NAVIGATION
// =====================================================================

// == login SPV
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_NIK'), '080812', 0)
Mobile.hideKeyboard()
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/input_Password'), 10)
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_Password'), '212223', 0)
Mobile.hideKeyboard()
Mobile.delay(3)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_Login'), 0)
Mobile.delay(3)

// == masuk ke dashboard
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_ListProductionOrder'), 0)
//// == coba refresh
//Mobile.comment("Melakukan Pull-to-Refresh (Swipe Down)...")
//
//// LOGIKA: Swipe dari posisi atas (20%) ke bawah (70%)
//// Gunakan variabel yang sudah ada (x, startY, endY) tanpa 'int'
//x = (int)(deviceWidth * 0.5)      // Tengah layar horizontal
//startY = (int)(deviceHeight * 0.20) // Mulai dari agak atas
//endY = (int)(deviceHeight * 0.70)   // Tarik jauh ke bawah
//
//Mobile.swipe(x, startY, x, endY)
//
//// Wajib beri delay agak lama karena biasanya ada loading spinner setelah refresh
//Mobile.delay(3)
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/search_Cari_NomorPRO'), '2000780825', 0)
Mobile.hideKeyboard()

// =====================================================================
// DEKLARASI VARIABEL GLOBAL (HANYA SEKALI DI SINI)
// =====================================================================
int deviceWidth = Mobile.getDeviceWidth()
int deviceHeight = Mobile.getDeviceHeight()

// == code untuk swipe layar KE KIRI
int y = (int)(deviceHeight * 0.5)
int startX = (int)(deviceWidth * 0.9)
int endX = (int)(deviceWidth * 0.1)
Mobile.swipe(startX, y, endX, y)
Mobile.delay(1)

// == Navigasi Menu
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/informasibarang_umurproses'), 0)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_Detail'), 0)
Mobile.delay(2)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_Detail'), 0)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_StatusBarang'), 0)
Mobile.delay(2)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_StatusBarang'), 0)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_DesignMaterial'), 0)
Mobile.delay(2)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_DesignMaterial'), 0)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_Sertifikasi'), 0)
Mobile.delay(2)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_Sertifikasi'), 0)

// =====================================================================
// SCROLL LOGIC 1 (History & Orotig)
// =====================================================================
Mobile.comment("Mulai scroll konten pertama...")

// get driver Appium (hanya deklarasi 1x)
AppiumDriver driver = MobileDriverFactory.getDriver()

// declare variabel loop
int maxScrolls = 15
int scrollCount = 0
String pageSourceBefore = ""
String pageSourceAfter = "starting"

// deklarasi variabel koordinat scroll (Pertama kali dideklarasikan sbg int)
int x = (int)(deviceWidth * 0.5)
int startY = (int)(deviceHeight * 0.7)
int endY = (int)(deviceHeight * 0.3)

// loop scroll pertama
while (pageSourceBefore != pageSourceAfter && scrollCount < maxScrolls) {
	pageSourceBefore = driver.getPageSource()
	Mobile.comment("Melakukan scroll ke-" + (scrollCount + 1))
	Mobile.swipe(x, startY, x, endY)
	Mobile.delay(2)
	pageSourceAfter = driver.getPageSource()
	scrollCount++
}

Mobile.comment("Selesai scroll pertama.")
Mobile.delay(1)

// klik button history
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_History'), 0)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_Orotig'), 0)

// == scroll berikutnya (Scroll Kedua) ==
Mobile.comment("Mulai scroll konten kedua...")

scrollCount = 0
pageSourceBefore = ""
pageSourceAfter = "starting"

// loop scroll kedua
while (pageSourceBefore != pageSourceAfter && scrollCount < maxScrolls) {
	pageSourceBefore = driver.getPageSource()
	Mobile.comment("Melakukan scroll ke-" + (scrollCount + 1))
	Mobile.swipe(x, startY, x, endY)
	Mobile.delay(2)
	pageSourceAfter = driver.getPageSource()
	scrollCount++
}

Mobile.comment("Selesai scroll kedua.")
Mobile.delay(1)

Mobile.tap(findTestObject('Object Repository/DigitalProPlus/tap_Back_aftOrotig'), 0)
Mobile.hideKeyboard()

// == code untuk swipe layar KE KANAN
// (Tidak perlu pakai 'int' lagi karena y, startX, endX sudah dideclare di atas)
y = (int)(deviceHeight * 0.5)
startX = (int)(deviceWidth * 0.1)
endX = (int)(deviceWidth * 0.9)
Mobile.swipe(startX, y, endX, y)
Mobile.delay(2)

// == button pilih pro spv
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_PilihPro'), 0)
Mobile.delay(3)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/checkbox_spv'), 0)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_tolakQC_spv'), 0)
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_Catatan_Tidak_Lolos_QC'), 'Tidak lolos QC karena terdapat cacat pada rangka', 0)
Mobile.hideKeyboard()

// =====================================================================
// SCROLL LOGIC 2 (Mencari Dropdown)
// =====================================================================

def dropdownTujuan = findTestObject('Object Repository/DigitalProPlus/dropdown_DesainDanModelMaster')
Mobile.comment("Mencari dropdown 'Desain & Model Master'...")

maxScrolls = 5
scrollCount = 0

while (!Mobile.verifyElementVisible(dropdownTujuan, 1, FailureHandling.OPTIONAL) && scrollCount < maxScrolls) {
	Mobile.comment("Dropdown belum terlihat. Melakukan scroll kecil ke-" + (scrollCount + 1))
	
	// Update nilai koordinat (tanpa 'int')
	x = (int)(deviceWidth * 0.5)
	startY = (int)(deviceHeight * 0.6)
	endY = (int)(deviceHeight * 0.4)
	
	Mobile.swipe(x, startY, x, endY)
	Mobile.delay(1)
	scrollCount++
}

Mobile.delay(1)
Mobile.comment("Dropdown ditemukan. Melakukan tap...")
Mobile.tap(dropdownTujuan, 0)
Mobile.delay(1)


// =====================================================================
// SCROLL LOGIC 3 (NANO SCROLL - SANGAT HALUS UNTUK B1 & B3)
// =====================================================================

// Reset scroll count
scrollCount = 0
maxScrolls = 10 // Kita beri limit 10, tapi karena jaraknya pendek, ini aman.

// ====================================================
// CONFIG NANO SCROLL (PENTING)
// ====================================================
// Jarak swipe diperpendek drastis. 
// Dari titik 50% (tengah) ke 45% (sedikit ke atas). 
// Hanya geser 5% layar. Ini sangat pelan.
startY = (int)(deviceHeight * 0.50)
endY = (int)(deviceHeight * 0.45) 

// 1. CARI DAN TAP CHECKBOX B1
// ============================
def checkboxB1 = findTestObject('Object Repository/DigitalProPlus/checkbox_B_B1')

Mobile.comment("Mencari Checkbox B1 dengan Nano-Scroll (5% range)...")

boolean isFound = Mobile.verifyElementVisible(checkboxB1, 1, FailureHandling.OPTIONAL)

while (!isFound && scrollCount < maxScrolls) {
	Mobile.comment("Scroll nano ke-" + (scrollCount + 1))
	
	// Swipe sangat pendek
	Mobile.swipe(x, startY, x, endY)
	
	// Delay diperlama sedikit agar layar benar-benar berhenti bergerak sebelum cek
	Mobile.delay(2) 
	
	isFound = Mobile.verifyElementVisible(checkboxB1, 1, FailureHandling.OPTIONAL)
	scrollCount++
}

if (isFound) {
	Mobile.comment("Checkbox B1 ditemukan.")
	Mobile.tap(checkboxB1, 0)
} else {
	Mobile.keyword("MarkFailed", "Checkbox B1 tidak ditemukan.")
}

Mobile.delay(1)

// 2. CARI DAN TAP CHECKBOX B3
// ============================
// Biasanya B3 ada tepat di bawah B1. Kita reset scroll count.
def checkboxB3 = findTestObject('Object Repository/DigitalProPlus/checkbox_B_B3')

scrollCount = 0
isFound = Mobile.verifyElementVisible(checkboxB3, 1, FailureHandling.OPTIONAL)

Mobile.comment("Mencari Checkbox B3 dengan Nano-Scroll...")

while (!isFound && scrollCount < maxScrolls) {
	Mobile.comment("Scroll nano ke-" + (scrollCount + 1))
	
	// Koordinat sama (5% range)
	Mobile.swipe(x, startY, x, endY)
	
	Mobile.delay(2)
	
	isFound = Mobile.verifyElementVisible(checkboxB3, 1, FailureHandling.OPTIONAL)
	scrollCount++
}

if (isFound) {
	Mobile.comment("Checkbox B3 ditemukan.")
	Mobile.tap(checkboxB3, 0)
} else {
	Mobile.keyword("MarkFailed", "Checkbox B3 tidak ditemukan.")
}

// =====================================================================
// SCROLL LOGIC 2 (Mencari Dropdown Casting)
// =====================================================================

//// Ganti target ke Dropdown Casting
//def dropdownCasting = findTestObject('Object Repository/DigitalProPlus/dropdown_Casting_C')
//Mobile.comment("Mencari dropdown 'Casting'...")
//
//maxScrolls = 5
//scrollCount = 0
//
//// Cek awal sebelum loop
//boolean isDropdownFound = Mobile.verifyElementVisible(dropdownCasting, 1, FailureHandling.OPTIONAL)
//
//while (!isDropdownFound && scrollCount < maxScrolls) {
//	Mobile.comment("Dropdown Casting belum terlihat. Scroll ke-" + (scrollCount + 1))
//	
//	// Update nilai koordinat scroll standar (60% ke 40%)
//	x = (int)(deviceWidth * 0.5)
//	startY = (int)(deviceHeight * 0.6)
//	endY = (int)(deviceHeight * 0.4)
//	
//	Mobile.swipe(x, startY, x, endY)
//	Mobile.delay(2) // Delay penting untuk stabilitas
//	
//	isDropdownFound = Mobile.verifyElementVisible(dropdownCasting, 1, FailureHandling.OPTIONAL)
//	scrollCount++
//}
//
//if (isDropdownFound) {
//	Mobile.comment("Dropdown Casting ditemukan. Melakukan tap...")
//	Mobile.tap(dropdownCasting, 0)
//} else {
//	Mobile.keyword("MarkFailed", "Dropdown Casting tidak ditemukan setelah scroll.")
//}
//
//Mobile.delay(1)
//
//// =====================================================================
//// SCROLL LOGIC 3 (NANO SCROLL - UNTUK C2 & C3)
//// =====================================================================
//
//// Reset scroll count
//scrollCount = 0
//maxScrolls = 10
//
//// ====================================================
//// CONFIG NANO SCROLL (PENTING)
//// ====================================================
//// Jarak swipe diperpendek drastis (50% ke 45%)
//startY = (int)(deviceHeight * 0.50)
//endY = (int)(deviceHeight * 0.45)
//
//// 1. CARI DAN TAP CHECKBOX C2
//// ============================
//// Pastikan nama object di repository sesuai
//def checkboxC2 = findTestObject('Object Repository/DigitalProPlus/checkbox_C_C2')
//
//Mobile.comment("Mencari Checkbox C2 dengan Nano-Scroll...")
//
//boolean isFound = Mobile.verifyElementVisible(checkboxC2, 1, FailureHandling.OPTIONAL)
//
//while (!isFound && scrollCount < maxScrolls) {
//	Mobile.comment("Scroll nano cari C2 ke-" + (scrollCount + 1))
//	
//	// Swipe sangat pendek (Nano)
//	Mobile.swipe(x, startY, x, endY)
//	
//	// Delay 2 detik agar tidak crash "Instrumentation Process"
//	Mobile.delay(2)
//	
//	isFound = Mobile.verifyElementVisible(checkboxC2, 1, FailureHandling.OPTIONAL)
//	scrollCount++
//}
//
//if (isFound) {
//	Mobile.comment("Checkbox C2 ditemukan.")
//	Mobile.tap(checkboxC2, 0)
//} else {
//	Mobile.keyword("MarkFailed", "Checkbox C2 tidak ditemukan.")
//}
//
//Mobile.delay(1)
//
//// 2. CARI DAN TAP CHECKBOX C3
//// ============================
//def checkboxC3 = findTestObject('Object Repository/DigitalProPlus/checkbox_C_C3')
//
//scrollCount = 0
//isFound = Mobile.verifyElementVisible(checkboxC3, 1, FailureHandling.OPTIONAL)
//
//Mobile.comment("Mencari Checkbox C3 dengan Nano-Scroll...")
//
//while (!isFound && scrollCount < maxScrolls) {
//	Mobile.comment("Scroll nano cari C3 ke-" + (scrollCount + 1))
//	
//	// Koordinat sama (Nano)
//	Mobile.swipe(x, startY, x, endY)
//	
//	Mobile.delay(2)
//	
//	isFound = Mobile.verifyElementVisible(checkboxC3, 1, FailureHandling.OPTIONAL)
//	scrollCount++
//}
//
//if (isFound) {
//	Mobile.comment("Checkbox C3 ditemukan.")
//	Mobile.tap(checkboxC3, 0)
//} else {
//	Mobile.keyword("MarkFailed", "Checkbox C3 tidak ditemukan.")
//}
// == button tolak QC Akhir
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_TolakQC_merah_spv'), 0)
Mobile.delay(3)
// -- logout
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_Logout_spv'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_Logout_spv'), 0)
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_ConfirmKeluar'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_ConfirmKeluar'), 0)

//// == start FLOW 3
//// == login craftman
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_NIK'), '990321', 0)
Mobile.hideKeyboard()
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/input_Password'), 10)
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_Password'), '123', 0)
Mobile.hideKeyboard()
Mobile.delay(3)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_Login'), 0)
Mobile.delay(3)
// == masuk ke dashboard
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_search_CariNomorPRO'), '2000780825', 0)
Mobile.hideKeyboard()
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/view_check_alasan_TolakQC'), 0)
Mobile.delay(2)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_cross_alasanTidakLolosQC'), 0)
Mobile.delay(2)
Mobile.hideKeyboard()
// == start memilih button pilih pro
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_PilihPro'), 10)
Mobile.delay(3)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/checkbox_KirimKeQC'), 10)
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_KirimKeQC_pertama'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_KirimKeQC_pertama'), 0)
Mobile.delay(3)
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_KirimKeQC_kedua'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_KirimKeQC_kedua'), 0)
Mobile.delay(3)
// == logout
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_Logout'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_Logout'), 0)
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/button_ConfirmKeluar'), 10)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_ConfirmKeluar'), 0)

// == start FLOW 4 terima QC
// == login spv
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_NIK'), '080812', 0)
Mobile.hideKeyboard()
Mobile.waitForElementPresent(findTestObject('Object Repository/DigitalProPlus/input_Password'), 10)
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/input_Password'), '212223', 0)
Mobile.hideKeyboard()
Mobile.delay(3)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_Login'), 0)
Mobile.delay(3)

// == masuk ke dashboard
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_ListProductionOrder'), 0)
// == search no PRO
Mobile.setText(findTestObject('Object Repository/DigitalProPlus/search_Cari_NomorPRO'), '2000780825', 0)
Mobile.hideKeyboard()
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_PilihPro'), 0)
Mobile.delay(3)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/checkbox_spv'), 0)
Mobile.tap(findTestObject('Object Repository/DigitalProPlus/button_lolosQC_spv'), 0)


