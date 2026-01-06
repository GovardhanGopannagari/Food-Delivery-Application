package com.gov.model;

public class Menu {
	
	
	private int menuId;
	private int restarentId;
	private String itemName;
	private String description;
	private int price;
	private int rating;
	private String imageUrl;
	private String type;
	private String isAvailable;
	public Menu(){
		
	}
	public Menu(int menuId, int restarentId, String itemName, String description, int price, int rating,
			String imageUrl, String type, String isAvailable) {
		super();
		this.menuId = menuId;
		this.restarentId = restarentId;
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.rating = rating;
		this.imageUrl = imageUrl;
		this.type = type;
		this.isAvailable = isAvailable;
	}
	public int getMenuId() {
		return menuId;
	}
	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}
	public int getRestarentId() {
		return restarentId;
	}
	public void setRestarentId(int restarentId) {
		this.restarentId = restarentId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(String isAvailable) {
		this.isAvailable = isAvailable;
	}
	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", restarentId=" + restarentId + ", itemName=" + itemName + ", description="
				+ description + ", price=" + price + ", rating=" + rating + ", imageUrl=" + imageUrl + ", type=" + type
				+ ", isAvailable=" + isAvailable + "]";
	}
	
	
	

}
