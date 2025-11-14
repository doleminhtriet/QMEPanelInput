package modules.pqme;

import org.sikuli.script.*;
import org.sikuli.script.support.FindFailedDialog;

import core.ScreenHelper;
import lib.ConstantsInfo;
import lib.Utilities;

public class PQMEForm_Info {
	private final Screen screen = new Screen(0); // main display
	private final PQMEAnchors a = new PQMEAnchors();

	public void open() throws FindFailed {
		// Chrome is already open at the page.
		Match m = screen.exists(a.CLAIM_NUMBER, 8);
		if (m == null) {
			System.out.println("❌ CLAIM_NUMBER not visible. Screenshot in /logs");
			screen.capture().save("logs", "claim_label_missing.png");
			// try relaxed match once
			if (screen.exists(a.CLAIM_NUMBER.similar(0.78f), 5) == null) {
				throw new FindFailed("CLAIM_NUMBER label not found. Check zoom=100%, scaling=100%, recapture images.");
			}
		}
		screen.wait(a.CLAIM_NUMBER, 10);
	}

	public void fillFirstTab(PQME pqmeInfoTab) throws FindFailed {
		// Claim #
		screen.click(a.CLAIM_NUMBER.targetOffset(180, 0));
		screen.type(pqmeInfoTab.getClaimNumber());

		screen.type(Key.TAB);

		screen.type(pqmeInfoTab.getDateOfInjury());

		screen.type(Key.TAB);

		screen.type(pqmeInfoTab.getRequestingParty());

		screen.type(Key.TAB);

		screen.type(pqmeInfoTab.getfNamePhys());

		screen.type(Key.TAB);

		screen.type(pqmeInfoTab.getlNamePhys());

		screen.type(Key.TAB);

		screen.type(pqmeInfoTab.getSpecialtyTreating());

		screen.type(Key.TAB);

		screen.type(pqmeInfoTab.getQmeSpecialty());

		screen.type(Key.TAB);

		screen.type(pqmeInfoTab.getOpposingParty());

		screen.type(Key.TAB);

		screen.type(Key.DOWN);

		screen.type(Key.DOWN);

		screen.type(Key.ENTER);
		screen.type(Key.TAB);

		while (true) {
			if (screen.exists(a.LB_DateOfRequest, 500) != null) {
				screen.click(a.LB_DateOfRequest.targetOffset(180, 0));
				screen.type(Key.TAB);
				screen.type(Key.TAB);
				screen.type(pqmeInfoTab.getDateOfRequest());
				screen.type(Key.TAB);
				break; // ✅ stop looping
			} else {
				System.out.println("⚠️ Date of Request not found — skipping.");
				break;
			}
		}

	}

	public void fillEmployeeStep2(PQME pqmeInfoTab) throws FindFailed {
		final int QUICK = 10; // 10 sec max per check
		final float RELAXED = 0.78f;

		System.out.println("\n=== FILLING EMPLOYEE STEP 2 ===");

		// === 1. Wait for STEP2 indicator (quick check) ===
		if (screen.exists(a.STEP2, QUICK) == null) {
			System.out.println("STEP2 not visible yet. Saving screenshot...");
			// save("STEP2_NOT_READY");
			throw new FindFailed("Step 2 did not load. Check goToStep2() or server.");
		}
		System.out.println("Step 2 of 8 confirmed.");

		// === 2. Wait for EMPLOYEE_FNAME label ===
		Match fnameLabel = screen.exists(a.EMPLOYEE_FNAME, QUICK);
		if (fnameLabel == null) {
			fnameLabel = screen.exists(a.EMPLOYEE_FNAME.similar(RELAXED), QUICK);
		}
		if (fnameLabel == null) {
			System.out.println("EMPLOYEE_FNAME label not found → skipping");
			// save("MISSING_EMPLOYEE_FNAME");
			return;
		}
		System.out.println("Employee First Name label found.");

		// === 3. Confirm EMPLOYEE_INFO section ===
		if (screen.exists(a.EMPLOYEE_INFO, QUICK) == null) {
			System.out.println("EMPLOYEE_INFO section missing → skipping");
			// save("MISSING_EMPLOYEE_SECTION");
			return;
		}

		// === 4. Click into form ===
		try {

			Match m = screen.wait(a.EMPLOYEE_FNAME, 15);
			if (m == null) {
				throw new FindFailed("Textbox no ready");
			}

			screen.click(a.EMPLOYEE_FNAME.targetOffset(-49, 25));
			System.out.println("Clicked into Employee form.");
		} catch (Exception e) {
			throw new FindFailed("Click failed: " + e.getMessage());
		}

		// === 5. Fill fields ===
		screen.type(pqmeInfoTab.getApplicantFName());
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getApplicantMName());
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getApplicantLName());
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getApplicantAddress());
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getApplicantZip());
		screen.type(Key.TAB);

		System.out.println("Employee Step 2 filled.");
	}

	public void fillApplicantAttorneyStep3(PQME pqmeInfoTab) throws FindFailed {
		// Step 1: Verify EMPLOYEE_FNAME label is visible
		Match m = screen.exists(a.ATTORNEY_FNAME, 300);
		if (m == null) {
			System.out.println("❌ EMPLOYEE_FNAME not visible. Screenshot saved in /logs");
			screen.capture().save("logs", "EMPLOYEE_FNAME.png");

			// Try relaxed match
			if (screen.exists(a.ATTORNEY_FNAME.similar(0.78f), 5) == null) {
				throw new FindFailed(
						"EMPLOYEE_FNAME label not found. Check zoom=100%, scaling=100%, recapture images.");
			}
		}

		// Step 2: Wait for EMPLOYEE_INFO section to appear (up to 10 seconds)
		// if (screen.exists(a.ATTORNEY_INFO, 100) == null) {
		// System.out.println("⚠️ ATTORNEY_INFO section not found — skipping fill.");
		// return; // Exit early if section isn't present
		// }

		// Step 3: Click CONTINUE to enter the section
		screen.click(a.ATTORNEY_FNAME.targetOffset(-3, 22));

		// Wait time for mouse moving
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Step 4: Fill the fields
		screen.type(ConstantsInfo.APPLICANT_ATTORNEY_FNAME);
		screen.type(Key.TAB);
		screen.type(ConstantsInfo.APPLICANT_ATTORNEY_LNAME);
		screen.type(Key.TAB);
		screen.type(ConstantsInfo.APP_LAW_FIRM_PHONE);
		screen.type(Key.TAB);
		screen.type("");
		screen.type(Key.TAB);
		screen.type(ConstantsInfo.APP_LAW_FIRM);
		screen.type(Key.ENTER);
	}

	public void fillEmployerInfoStep4(PQME pqmeInfoTab) throws FindFailed {
		// Step 1: Verify EMPLOYEE_FNAME label is visible
		Match m = screen.exists(a.EMPLOYER_NAME, 300);
		if (m == null) {
			System.out.println("❌ EMPLOYER_NAME not visible. Screenshot saved in /logs");
			screen.capture().save("logs", "EMPLOYER_NAME.png");

			// Try relaxed match
			if (screen.exists(a.EMPLOYER_NAME.similar(0.78f), 5) == null) {
				throw new FindFailed("EMPLOYER_NAME label not found. Check zoom=100%, scaling=100%, recapture images.");
			}
		}

		// Step 2: Wait for EMPLOYER_INFO section to appear (up to 10 seconds)
		// if (screen.exists(a.EMPLOYER_INFO, 100) == null) {
		// System.out.println("⚠️ EMPLOYER_NAME section not found — skipping fill.");
		// return; // Exit early if section isn't present
		// }

		m = screen.wait(a.EMPLOYER_NAME, 15);
		if (m == null) {
			throw new FindFailed("Textbox no ready");
		}

		// Step 3: Click CONTINUE to enter the section
		screen.click(a.EMPLOYER_NAME.targetOffset(-35, 25));

		// Wait time for mouse moving
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Step 4: Fill the fields
		screen.type(pqmeInfoTab.getEmployer());
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getClaimFName());
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getClaimLName());
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getClaimPhone());
		screen.type(Key.TAB);
		screen.type("");
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getClaimCompany());
		screen.type(Key.ENTER);

		// No recursion! The method ends here.
	}

	public void fillDefenseInfoStep5(PQME pqmeInfoTab) throws FindFailed {
		// Step 1: Verify EMPLOYEE_FNAME label is visible
		Match m = screen.exists(a.STEP5, 300);
		if (m == null) {
			System.out.println("❌ STEP5 not visible. Screenshot saved in /logs");
			screen.capture().save("logs", "STEP5.png");

			// Try relaxed match
			if (screen.exists(a.STEP5.similar(0.78f), 5) == null) {
				throw new FindFailed("STEP5 label not found. Check zoom=100%, scaling=100%, recapture images.");
			}
		}

		// Step 2: Wait for DEFENSE_INFO section to appear (up to 10 seconds)
		if (screen.exists(a.DEFENSE_INFO, 100) == null) {
			System.out.println("⚠️ DEFENSE_INFO section not found — skipping fill.");
			return; // Exit early if section isn't present
		}

		m = screen.wait(a.DEFENSE_ATT_FNAME, 15);
		if (m == null) {
			throw new FindFailed("Textbox no ready");
		}

		// Step 3: Click CONTINUE to enter the section
		screen.click(a.DEFENSE_ATT_FNAME.targetOffset(-40, 25));

		// Wait time for mouse moving
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Step 4: Fill the fields
		screen.type(pqmeInfoTab.getDefenseAttFName());
		screen.type(Key.TAB);

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		screen.type(pqmeInfoTab.getDefenseAttLName());
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getDefenseAttPhone());
		screen.type(Key.TAB);
		screen.type("");
		screen.type(Key.TAB);
		screen.type(pqmeInfoTab.getDefenseLawFirm());
		screen.type(Key.ENTER);
		screen.type(Key.TAB);
		screen.type(Key.TAB);
		screen.type(Key.TAB);
		screen.type(Key.ENTER);
	}

	public void fillDeclarationStep6(PQME pqmeInfoTab) throws FindFailed {
		// Step 1: Verify EMPLOYEE_FNAME label is visible
		Match m = screen.exists(a.STEP6, 300);
		if (m == null) {
			System.out.println("❌ STEP6 not visible. Screenshot saved in /logs");
			screen.capture().save("logs", "STEP5.png");

			// Try relaxed match
			if (screen.exists(a.STEP6.similar(0.78f), 5) == null) {
				throw new FindFailed("STEP5 label not found. Check zoom=100%, scaling=100%, recapture images.");
			}
		}

		// Step 2: Wait for DEFENSE_INFO section to appear (up to 10 seconds)
		if (screen.exists(a.DECLARATION_FORM, 100) == null) {
			System.out.println("⚠️ DEFENSE_INFO section not found — skipping fill.");
			return; // Exit early if section isn't present
		}

		// Step 3: Click CONTINUE to enter the section
		screen.click(a.REQUESTOR_FNAME.targetOffset(-27, 25));

		// Wait time foraddButton mouse moving
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Step 4: Fill the fields
		screen.type(ConstantsInfo.REQUESTOR_FNAME);
		screen.type(Key.TAB);
		screen.type(ConstantsInfo.REQUESTOR_LNAME);
		screen.type(Key.TAB);
		screen.type(Key.SPACE);
		screen.type(Key.TAB);
		screen.type(Key.SPACE);
		screen.type(Key.TAB);
		screen.type(Key.TAB);
		screen.type(Key.ENTER);

	}

	public void uploadFileStep7(PQME pqmeInfoTab) throws FindFailed {
		// Step 1: Verify EMPLOYEE_FNAME label is visible
		Match m = screen.exists(a.BT_UPLOAD, 300);
		if (m == null) {
			System.out.println("❌ BT_UPLOAD not visible. Screenshot saved in /logs");
			screen.capture().save("logs", "BT_UPLOAD.png");

			// Try relaxed match
			if (screen.exists(a.BT_UPLOAD.similar(0.78f), 5) == null) {
				throw new FindFailed("BT_UPLOAD label not found. Check zoom=100%, scaling=100%, recapture images.");
			}
		}

		// Step 2: Wait for DEFENSE_INFO section to appear (up to 10 seconds)
		if (screen.exists(a.BT_UPLOAD, 100) == null) {
			System.out.println("⚠️ BT_UPLOAD section not found — skipping fill.");
			return; // Exit early if section isn't present
		}

		// Step 3: Click BT_UPLOAD to enter the section
		screen.click(a.BT_UPLOAD.targetOffset(-27, 35));

		while (true) {
			if (screen.exists(a.BT_CHOOSE, 500) != null) {
				screen.click(a.BT_CHOOSE.targetOffset(180, 0));
				screen.type(Key.ENTER);
				screen.type(Key.TAB);
				screen.type(Key.TAB);
				break; // ✅ stop looping
			} else {
				System.out.println("⚠️ Date of Request not found — skipping.");
				break;
			}
		}

		screen.click(a.BT_CHOOSE.targetOffset(-27, 35));

		screen.type(Key.ENTER);
		screen.type(Key.TAB);

		// Wait up to 30 seconds for the ADD button to disappear
		boolean vanished = screen.waitVanish(a.BT_ADD, 30);

		if (vanished) {
			System.out.println("ADD button disappeared — clicking CONTINUE...");
			screen.click(a.CONTINUE);
		} else {
			System.out.println("Timeout: ADD button still visible after 30 seconds.");
		}
	}

	public void continueNext() throws FindFailed {
		screen.click(a.CONTINUE);
	}

	public void selectLaborCodeByIndex(String code) throws FindFailed {
		screen.click(PQMEAnchors.CONTINUE); // click Continue button
		System.out.println("⏳ Waiting for Step 1 to finish...");
		screen.waitVanish(a.STEP1, 30); // wait up to 30s until Step 1 text disappears
		System.out.println("✅ Step 2 loaded!");
	}

	private void tabAndType(String text) throws FindFailed {
		screen.type(Key.TAB);
		screen.type(text);
	}

	public void goToStep2() throws FindFailed {
		final int MAX_WAIT = 900; // 15 min
		long start = System.currentTimeMillis();

		System.out.println("\nClicking [Continue] on Step 1...");
		try {
			screen.click(a.CONTINUE);
			Utilities.saveScreenshot("after_continue_step1");
		} catch (Exception e) {
			Utilities.saveScreenshot("continue_click_failed");
			throw new FindFailed("Failed to click Continue button: " + e.getMessage());
		}

		System.out.println("Waiting for Step 2 of 8 to appear (up to 15 min)...");

		// === WAIT FOR STEP 2 INDICATOR ===
		Match step2 = screen.wait(a.STEP2, MAX_WAIT);

		if (step2 == null) {
			Utilities.saveScreenshot("STEP2_TIMEOUT_15MIN");
			throw new FindFailed("Step 2 did NOT load after 15 minutes. "
					+ "Check internet, DWC server, or recapture 'step2.png' at 100% zoom.");
		}

		long elapsed = (System.currentTimeMillis() - start) / 1000;
		System.out.printf("STEP 2 LOADED in %d seconds!\n", elapsed);
		Utilities.saveScreenshot("step2_loaded");

		// === CONFIRM EMPLOYEE FORM IS READY ===
		if (screen.exists(a.EMPLOYEE_FNAME, 15) == null) {
			Utilities.saveScreenshot("EMPLOYEE_FNAME_NOT_VISIBLE");
			throw new FindFailed("Step 2 loaded but Employee First Name field not visible. "
					+ "Form may be loading slowly or image mismatch.");
		}
		System.out.println("Employee First Name field confirmed → Step 2 ready!");
	}

	public void goToStep3() throws FindFailed {
		System.out.println("\nClicking [Continue] on Step 2...");
		screen.click(a.CONTINUE);
		screen.click(a.CONTINUE);
		Utilities.saveScreenshot("after_continue_step2");

		System.out.println("Waiting for Step 3 to load (up to 15 minutes)...");
		long start = System.currentTimeMillis();

		// Wait for "Step 3 of 8" to appear
		Match step3 = screen.wait(a.STEP3, 900); // 15 minutes max

		long elapsed = (System.currentTimeMillis() - start) / 1000;
		System.out.printf("STEP 3 LOADED in %d seconds!\n", elapsed);
		Utilities.saveScreenshot("step3_loaded");

		// Optional: confirm Employee tab is visible
		if (screen.exists(a.ATTORNEY_FNAME, 10) == null) {
			throw new FindFailed("Step 3 loaded but Employee form not visible.");
		}
	}

	public void goToStep4() throws FindFailed {
		System.out.println("\nClicking [Continue] on Step 3...");

		while (true) {
			if (screen.exists(a.ATTORNEY_ZIP_CODE, 500) != null) {
				screen.click(a.CONTINUE);
				Utilities.saveScreenshot("after_continue_step3");
				break; // ✅ stop looping
			} else {
				System.out.println("⚠️ Date of Request not found — skipping.");
				break;
			}
		}

		System.out.println("Waiting for Step 4 to load (up to 15 minutes)...");
		long start = System.currentTimeMillis();

		// Wait for "Step 3 of 8" to appear
		Match step4 = screen.wait(a.STEP4, 900); // 15 minutes max

		long elapsed = (System.currentTimeMillis() - start) / 1000;
		System.out.printf("STEP 4 LOADED in %d seconds!\n", elapsed);
		Utilities.saveScreenshot("step4_loaded");

		// Optional: confirm Employee tab is visible
		if (screen.exists(a.ATTORNEY_FNAME, 10) == null) {
			throw new FindFailed("Step 4 loaded but ATTORNEY FIRST NAME form not visible.");
		}
	}

	public void goToStep5() throws FindFailed {
		System.out.println("\nClicking [Continue] on Step 4...");

		while (true) {
			if (screen.exists(a.ATTORNEY_ZIP_CODE, 500) != null) {
				screen.click(a.CONTINUE);
				Utilities.saveScreenshot("after_continue_step4");
				break; // ✅ stop looping
			} else {
				System.out.println("⚠️ Zip Code box not found — skipping.");
				break;
			}
		}
		screen.click(a.CONTINUE);
		System.out.println("Waiting for Step 4 to load (up to 15 minutes)...");
		long start = System.currentTimeMillis();

		// Wait for "Step 3 of 8" to appear
		Match step5 = screen.wait(a.STEP5, 900); // 15 minutes max

		long elapsed = (System.currentTimeMillis() - start) / 1000;
		System.out.printf("STEP 5 LOADED in %d seconds!\n", elapsed);
		Utilities.saveScreenshot("step5_loaded");

		// Optional: confirm Employee tab is visible
		if (screen.exists(a.DEFENSE_ATT_FNAME, 10) == null) {
			throw new FindFailed("Step 5 loaded but DEFENSE_ATT_FIRST NAME form not visible.");
		}
	}

}
