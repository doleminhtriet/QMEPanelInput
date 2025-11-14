package runner;

import org.sikuli.script.App;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Key;
import org.sikuli.script.Screen;

import lib.ConstantsInfo;
import modules.pqme.PQME;
import modules.pqme.PQMEAnchors;
import modules.pqme.PQMEForm_Info;

public class test {

	public static void main(String[] args) throws FindFailed {
		// App.open("/usr/bin/google-chrome"); // just the binary; no flags/URL
		lhttps: // efiling.dir.ca.gov/QMEO/pages/home.jsp

		App.focus("Google Chrome");
		PQMEAnchors a = new PQMEAnchors();
		Screen s = new Screen(0);
		// Step 3: Click BT_UPLOAD to enter the section
		s.click(a.BT_UPLOAD.targetOffset(0, 0));

		while (true) {
			if (s.exists(a.BT_CHOOSE, 500) != null) {

				// Wait time for mouse moving
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				s.click(a.BT_CHOOSE.targetOffset(0, 0));
				s.type(Key.ENTER);
				s.type(Key.TAB);
				s.type(Key.TAB);
				Key.scr
				break; // ✅ stop looping
			} else {
				System.out.println("⚠️ Date of Request not found — skipping.");
				break;
			}

		}
	}
}
