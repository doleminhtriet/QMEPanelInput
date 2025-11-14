// in PQMEAnchors.java
package modules.pqme;

import org.sikuli.script.ImagePath;
import org.sikuli.script.Pattern;

public class PQMEAnchors {
    static {
        String imgDir = new java.io.File("images/pqme/panelInfo").getAbsolutePath();
        ImagePath.add(imgDir);
        System.out.println("ImagePath set → " + imgDir);
    }
    public static final Pattern CLAIM_NUMBER = new Pattern("lb_ClaimNumber.png").similar(0.85f);
    public static final Pattern OPT_4060          = new Pattern("cb_4060.png").similar(0.85f);
    public static final Pattern CONTINUE     = new Pattern("bt_Continue.png").similar(0.85f);
    
    public static final Pattern CB_DISPUTE     = new Pattern("cb_DisputeType.png").similar(0.85f);
    
    public static final Pattern LB_DateOfRequest     = new Pattern("lb_DateOfRequest.png").similar(0.85f);
    
    public static final Pattern STEP1 = new Pattern("step1.png").similar(0.85f);
    public static final Pattern EMPLOYEE_INFO = new Pattern("lb_EmployeeInfo.png").similar(0.85f);
    public static final Pattern EMPLOYEE_FNAME = new Pattern("lb_EmployeeFname.png").similar(0.85f);
    
    
    public static final Pattern ATTORNEY_INFO = new Pattern("lb_AttorneyInfo.png").similar(0.85f);
    public static final Pattern ATTORNEY_FNAME = new Pattern("lb_AttorneyFname.png").similar(0.85f);
    public static final Pattern ATTORNEY_ZIP_CODE = new Pattern("lb_ZipCode.png").similar(0.85f);

    public static final Pattern EMPLOYER_INFO = new Pattern("lb_EmployerClaimInfo.png").similar(0.85f);
    public static final Pattern EMPLOYER_NAME = new Pattern("lb_EmployerName.png").similar(0.85f);

    public static final Pattern DEFENSE_INFO = new Pattern("lb_DefenseInfo.png").similar(0.85f);
    public static final Pattern DEFENSE_ATT_FNAME = new Pattern("lb_DefensAttFName.png").similar(0.85f);
    
    public static final Pattern DECLARATION_FORM = new Pattern("lb_Declaration.png").similar(0.85f);
    public static final Pattern REQUESTOR_FNAME = new Pattern("lb_RequestorFName.png").similar(0.85f);
    
    
    public static final Pattern BT_UPLOAD = new Pattern("bt_Upload.png").similar(0.85f);
    public static final Pattern BT_CHOOSE = new Pattern("bt_Choose.png").similar(0.85f);
    public static final Pattern BT_ADD = new Pattern("bt_Add.png").similar(0.85f);
    
    public static final Pattern STEP2 = new Pattern("step2.png").similar(0.85f);
    public static final Pattern STEP3 = new Pattern("step3.png").similar(0.85f);
    public static final Pattern STEP4 = new Pattern("step4.png").similar(0.85f);
    public static final Pattern STEP5 = new Pattern("step5.png").similar(0.85f);
    public static final Pattern STEP6 = new Pattern("step6.png").similar(0.85f);


   
}
