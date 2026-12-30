package Model;

public class Farmer {
	int farmerId;
	String farmerName;

	String mobile;
	String email;
	String password;

	public Farmer() {
		super();
		this.farmerId = farmerId;
		this.farmerName = farmerName;
		this.mobile = mobile;
		this.email = email;

		this.password = password;
	}

	public int getFarmerId() {
		return farmerId;
	}

	public void setFarmerId(int faramerId) {
		this.farmerId = faramerId;
	}

	public String getFarmerName() {
		return farmerName;
	}

	public void setFarmerName(String farmerName) {
		this.farmerName = farmerName;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Farmer [farmerId=" + farmerId + ", farmerName=" + farmerName + ", mobile=" + mobile + ", email=" + email
				+ ", password=" + password + "]";
	}

	
}
