package com.sutaruhin;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CountryService {
	@Autowired
	private CountryRepository repository;

	public List<Country> getCountryList(){

		return repository.findAll();
	}

	 public Country getCountry(String code) {

        Optional<Country> option = repository.findById(code);

        Country country = option.orElse(new Country());
        return country;
    }

	public void update(String code, String name, int population) {
		Country country = new Country(code, name, population);
		repository.save(country);

	}

	public void delete(String code) {

		repository.deleteById(code);

	}

}
