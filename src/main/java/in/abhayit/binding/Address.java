package in.abhayit.binding;

public class Address {

	private Integer AddressId;
	private String AddressName;
	private String AddressSpot;
	
	@Override
	public String toString() {
		return "Address [AddressId=" + AddressId + ", AddressName=" + AddressName + ", AddressSpot=" + AddressSpot
				+ "]";
	}
	public Integer getAddressId() {
		return AddressId;
	}
	public void setAddressId(Integer addressId) {
		AddressId = addressId;
	}
	public String getAddressName() {
		return AddressName;
	}
	public void setAddressName(String addressName) {
		AddressName = addressName;
	}
	public String getAddressSpot() {
		return AddressSpot;
	}
	public void setAddressSpot(String addressSpot) {
		AddressSpot = addressSpot;
	}
	
	
	
}
