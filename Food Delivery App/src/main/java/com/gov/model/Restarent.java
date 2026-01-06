package com.gov.model;

public class Restarent {
	
	private int restarentId;
	private String restarentName;
	private int adimId;
	private String address;
	private String type;
	private int rating;
	private String ETA;
	private String imageUrl;
	private String isAvailable;
	public Restarent(){
		
	}
	public Restarent(int restarentId, String restarentName, int adimId, String address, String type, int rating,
			String eTA, String imageUrl, String isAvailable) {
		super();
		this.restarentId = restarentId;
		this.restarentName = restarentName;
		this.adimId = adimId;
		this.address = address;
		this.type = type;
		this.rating = rating;
		ETA = eTA;
		this.imageUrl = imageUrl;
		this.isAvailable = isAvailable;
	}
	public int getRestarentId() {
		return restarentId;
	}
	public void setRestarentId(int restarentId) {
		this.restarentId = restarentId;
	}
	public String getRestarentName() {
		return restarentName;
	}
	public void setRestarentName(String restarentName) {
		this.restarentName = restarentName;
	}
	public int getAdimId() {
		return adimId;
	}
	public void setAdimId(int adimId) {
		this.adimId = adimId;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public String getETA() {
		return ETA;
	}
	public void setETA(String eTA) {
		ETA = eTA;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(String isAvailable) {
		this.isAvailable = isAvailable;
	}
	@Override
	public String toString() {
		return "Restarent [restarentId=" + restarentId + ", restarentName=" + restarentName + ", adimId=" + adimId
				+ ", address=" + address + ", type=" + type + ", rating=" + rating + ", ETA=" + ETA + ", imageUrl="
				+ imageUrl + ", isAvailable=" + isAvailable + "]";
	}
	

}
