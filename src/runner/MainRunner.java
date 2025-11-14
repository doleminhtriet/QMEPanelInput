package runner;

import org.sikuli.script.App;
import org.sikuli.script.ImagePath; // <-- add this
import org.sikuli.script.Key;

import modules.pqme.PQME;
import modules.pqme.PQMEForm_Info;

public class MainRunner {
	public static void main(String[] args) {
		try {
			// add your image folder(s) first
			String imgPath = new java.io.File("images/pqme/panelInfo").getAbsolutePath();
			// you can add more, e.g. common buttons:
			// ImagePath.add("images/common");

			// First Tab
			PQMEForm_Info form = new PQMEForm_Info();

			PQME objPQME = new PQME();
			objPQME.setClaimNumber("W2C81390");
			objPQME.setDateOfInjury("09/24/2025");
			objPQME.setQmeSpecialty("CHIROPRACTIC (DCH)");
			objPQME.setDateOfRequest("10/30/2025");
			objPQME.setApplicantFName("Hong");
			objPQME.setApplicantLName("Jiang");
			objPQME.setApplicantAddress("3813 COSBEY ST");
			objPQME.setApplicantZip("91706");
			
			objPQME.setEmployer("PROGRESSIVE GAMING LLC");
			objPQME.setClaimFName("AUSTIN");
			objPQME.setClaimLName("LOWE");
			objPQME.setClaimPhone("(877) 262-2727");
			objPQME.setClaimCompany("CNA CLAIMS PLUS BREA");
			
			//JEFFERI HAMILTON PASADENA	
			//80 S LAKE AVE STE 880 PASADENA CA 91101
			
			objPQME.setDefenseAttFName("JEWELLE");
			objPQME.setDefenseAttLName("PLUNKETT");
			objPQME.setDefenseAttPhone("(714) 480-3260");
			objPQME.setDefenseLawFirm("ANDERSON CHANG BREA");

			// Step 1
			form.open(); // now anchors can be found
			form.fillFirstTab(objPQME);

			// GO TO STEP 2 (waits 10 sec or 15 min)
			form.goToStep2(); // ← THIS IS YOUR FIX

			// Step 2
			form.fillEmployeeStep2(objPQME);

			// GO TO STEP 3 (waits 10 sec or 15 min)
			form.goToStep3(); // ← THIS IS YOUR FIX

			// Step 3
			form.fillApplicantAttorneyStep3(objPQME);

			// Step 4
			form.goToStep4();
			form.fillEmployerInfoStep4(objPQME);
			
			// Step 5
			form.goToStep5();
			form.fillDefenseInfoStep5(objPQME);
			
			// Step 6
			form.fillDeclarationStep6(objPQME);
			
			//step 7
			form.uploadFileStep7(objPQME);

			System.out.println("✅ PQME first tab completed successfully!");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void focusChrome() {
		try {
			// Try to find and focus the Chrome window
			App chrome = App.focus("Google Chrome");

			// If not found, launch Chrome manually
			if (chrome == null) {
				App.open("google-chrome");
				Thread.sleep(1000); // wait for it to open
				chrome = App.focus("Google Chrome");
			}

			if (chrome != null) {
				System.out.println("✅ Chrome window focused.");
			} else {
				System.out.println("⚠️ Chrome not found, please open it manually.");
			}

			Thread.sleep(300); // let focus settle
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
