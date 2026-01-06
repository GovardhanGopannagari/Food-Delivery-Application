package com.gov.dao;

import java.util.List;

import com.gov.model.Menu;

public interface MenuDAO {
	int addMenu(Menu menu);
	Menu getMenu(int menuId);
	List<Menu> getMenuByRestarentId(int restarentId);
	void updateMenu(Menu menu);
	void deleteMenu(int menuId);
	List<Menu> getAllMenu();


}
