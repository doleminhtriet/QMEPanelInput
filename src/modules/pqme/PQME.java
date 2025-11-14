package modules.pqme;

public class PQME {

	private String claimNumber;
	private String dateOfInjury;
	private String requestParty;
	private String fNamePhys;
	private String lNamePhys;
	private String specialtyTreating;
	private String qmeSpecialty;
	private String opposingParty;
	private String laborCode;
	private String dateOfRequest;

	private String applicantFName;
	private String applicantMName;
	private String applicantLName;
	private String applicantAddress;
	private String applicantZip;

	private String insuranceCarrier;

	private String claimAdministrator;

	// === Contact Information ===
	private String applicantAttorneyFName;
	private String applicantAttorneyLName;
	private String defenseAttorney;
	private String phoneNumber;
	private String emailAddress;

	// === CLAIM ===
	private String claimFName;
	private String claimLName;
	private String claimPhone;
	private String claimCompany;

	// === Employer ===
	private String employer;

	// === Defense Attorney ===
	private String defenseAttFName;
	private String defenseAttLName;
	private String defenseAttPhone;
	private String defenseLawFirm;

	// === Constructors ===
	public PQME() {
		requestParty = "APPLICANT ATTORNEY";
		fNamePhys = "UNKNOWN";
		lNamePhys = "UNKNOWN";
		specialtyTreating = "OTHER";
		opposingParty = "UNKNOWN";
		laborCode = "§ 4060";

		defenseAttPhone = "";
	}

	public String getClaimNumber() {
		return claimNumber;
	}

	public void setClaimNumber(String claimNumber) {
		this.claimNumber = claimNumber;
	}

	public String getDateOfInjury() {
		return dateOfInjury;
	}

	public void setDateOfInjury(String dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}

	public String getApplicantFName() {
		return applicantFName;
	}

	public void setApplicantFName(String applicantName) {
		this.applicantFName = applicantName;
	}

	public String getrequestParty() {
		return requestParty;
	}

	public void setrequestParty(String s) {
		this.requestParty = s;
	}

	public String getRequestingParty() {
		return requestParty;
	}

	public void setRequestingParty(String s) {
		this.requestParty = s;
	}

	public String getEmployer() {
		return employer;
	}

	public void setEmployer(String employer) {
		this.employer = employer;
	}

	public String getInsuranceCarrier() {
		return insuranceCarrier;
	}

	public void setInsuranceCarrier(String insuranceCarrier) {
		this.insuranceCarrier = insuranceCarrier;
	}

	public String getClaimAdministrator() {
		return claimAdministrator;
	}

	public void setClaimAdministrator(String claimAdministrator) {
		this.claimAdministrator = claimAdministrator;
	}

	public String getApplicantAttorneyFName() {
		return applicantAttorneyFName;
	}

	public void setApplicantAttorneyFName(String applicantAttorney) {
		this.applicantAttorneyFName = applicantAttorney;
	}

	public String getApplicantAttorneyLName() {
		return applicantAttorneyLName;
	}

	public void setApplicantAttorneyLName(String applicantAttorneyLName) {
		this.applicantAttorneyLName = applicantAttorneyLName;
	}

	public String getDefenseAttorney() {
		return defenseAttorney;
	}

	public void setDefenseAttorney(String defenseAttorney) {
		this.defenseAttorney = defenseAttorney;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getClaimFName() {
		return claimFName;
	}

	public void setClaimFName(String claimFName) {
		this.claimFName = claimFName;
	}

	public String getClaimLName() {
		return claimLName;
	}

	public void setClaimLName(String claimLName) {
		this.claimLName = claimLName;
	}

	public String getClaimPhone() {
		return claimPhone;
	}

	public void setClaimPhone(String claimPhone) {
		this.claimPhone = claimPhone;
	}

	public String getClaimCompany() {
		return claimCompany;
	}

	public void setClaimCompany(String claimCompany) {
		this.claimCompany = claimCompany;
	}

	public String getlNamePhys() {
		return lNamePhys;
	}

	public void setlNamePhys(String lNamePhys) {
		this.lNamePhys = lNamePhys;
	}

	public String getRequestParty() {
		return requestParty;
	}

	public void setRequestParty(String requestParty) {
		this.requestParty = requestParty;
	}

	public String getfNamePhys() {
		return fNamePhys;
	}

	public void setfNamePhys(String fNamePhys) {
		this.fNamePhys = fNamePhys;
	}

	public String getSpecialtyTreating() {
		return specialtyTreating;
	}

	public void setSpecialtyTreating(String specialtyTreating) {
		this.specialtyTreating = specialtyTreating;
	}

	public String getQmeSpecialty() {
		return qmeSpecialty;
	}

	public void setQmeSpecialty(String qmeSpecialty) {
		this.qmeSpecialty = qmeSpecialty;
	}

	public String getOpposingParty() {
		return opposingParty;
	}

	public void setOpposingParty(String opposingParty) {
		this.opposingParty = opposingParty;
	}

	public String getLaborCode() {
		return laborCode;
	}

	public void setLaborCode(String laborCode) {
		this.laborCode = laborCode;
	}

	public String getDateOfRequest() {
		return dateOfRequest;
	}

	public void setDateOfRequest(String dateOfRequest) {
		this.dateOfRequest = dateOfRequest;
	}

	public String getApplicantMName() {
		return applicantMName;
	}

	public void setApplicantMName(String applicantMName) {
		this.applicantMName = applicantMName;
	}

	public String getApplicantLName() {
		return applicantLName;
	}

	public void setApplicantLName(String applicantLName) {
		this.applicantLName = applicantLName;
	}

	public String getApplicantZip() {
		return applicantZip;
	}

	public void setApplicantZip(String applicantZip) {
		this.applicantZip = applicantZip;
	}

	public String getApplicantAddress() {
		return applicantAddress;
	}

	public void setApplicantAddress(String applicantAddress) {
		this.applicantAddress = applicantAddress;
	}

	public String getDefenseAttFName() {
		return defenseAttFName;
	}

	public void setDefenseAttFName(String defenseAttFName) {
		this.defenseAttFName = defenseAttFName;
	}

	public String getDefenseAttLName() {
		return defenseAttLName;
	}

	public void setDefenseAttLName(String defenseAttLName) {
		this.defenseAttLName = defenseAttLName;
	}

	public String getDefenseLawFirm() {
		return defenseLawFirm;
	}

	public void setDefenseLawFirm(String defenseLawFirm) {
		this.defenseLawFirm = defenseLawFirm;
	}

	public String getDefenseAttPhone() {
		return defenseAttPhone;
	}

	public void setDefenseAttPhone(String defenseAttPhone) {
		this.defenseAttPhone = defenseAttPhone;
	}

}
