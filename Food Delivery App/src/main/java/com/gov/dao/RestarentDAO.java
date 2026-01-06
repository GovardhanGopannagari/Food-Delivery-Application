package com.gov.dao;

import java.util.List;

import com.gov.model.Restarent;

public interface RestarentDAO {
	int addRestarent(Restarent restarent);
	Restarent getRestarent(int restarentId);
	void updateRestarent(Restarent restarent);
	void deleteRestarent(int restarentId);
	List<Restarent> getAllRestarent();

}
