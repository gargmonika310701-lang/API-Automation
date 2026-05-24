package Payloads;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClientRegisterRequest {
	
	private String model;
	private String make;
	private String os_Version;
	private String mob;
	private String countryCode;
	private String gcmId;
	private String utmSource;
	private String utmCampaign;
	private String utmContent;
	private String utmTerm;
	private String af_status;
	private String source;
	private String installReferrer;
	private String appsFlyerCustId;
	private String firebaseAppInstanceId;
	

	@JsonProperty("isEncrypMobNo")
	private boolean encrypMobNo;
	
	
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getMake() {
		return make;
	}
	public void setMake(String make) {
		this.make = make;
	}
	public String getOs_Version() {
		return os_Version;
	}
	public void setOs_Version(String os_Version) {
		this.os_Version = os_Version;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	public String getCountryCode() {
		return countryCode;
	}
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}
	public String getGcmId() {
		return gcmId;
	}
	public void setGcmId(String gcmId) {
		this.gcmId = gcmId;
	}
	public String getUtmSource() {
		return utmSource;
	}
	public void setUtmSource(String utmSource) {
		this.utmSource = utmSource;
	}
	public String getUtmCampaign() {
		return utmCampaign;
	}
	public void setUtmCampaign(String utmCampaign) {
		this.utmCampaign = utmCampaign;
	}
	public String getUtmContent() {
		return utmContent;
	}
	public void setUtmContent(String utmContent) {
		this.utmContent = utmContent;
	}
	public String getUtmTerm() {
		return utmTerm;
	}
	public void setUtmTerm(String utmTerm) {
		this.utmTerm = utmTerm;
	}
	public String getAf_status() {
		return af_status;
	}
	public void setAf_status(String af_status) {
		this.af_status = af_status;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getInstallReferrer() {
		return installReferrer;
	}
	public void setInstallReferrer(String installReferrer) {
		this.installReferrer = installReferrer;
	}
	public String getAppsFlyerCustId() {
		return appsFlyerCustId;
	}
	public void setAppsFlyerCustId(String appsFlyerCustId) {
		this.appsFlyerCustId = appsFlyerCustId;
	}
	public String getFirebaseAppInstanceId() {
		return firebaseAppInstanceId;
	}
	public void setFirebaseAppInstanceId(String firebaseAppInstanceId) {
		this.firebaseAppInstanceId = firebaseAppInstanceId;
	}
	public boolean isEncrypMobNo() {
		return encrypMobNo;
	}


	public void setEncrypMobNo(boolean encrypMobNo) {
		this.encrypMobNo = encrypMobNo;
	}
}
	
	
	
	

