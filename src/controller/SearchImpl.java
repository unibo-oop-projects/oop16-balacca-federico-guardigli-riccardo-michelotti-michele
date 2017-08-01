package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import model.Garment;

public class SearchImpl implements Search {
	
	List<Garment> SearchList = new ArrayList<>();

	@Override
	public List<Garment> searchByType(List<Garment> list, TypeDress typeDress) {
		
		
		this.SearchList = list.stream().filter(x -> x.getTypeDress() == typeDress).collect(Collectors.toList());
		
		return this.SearchList;
	}

}
