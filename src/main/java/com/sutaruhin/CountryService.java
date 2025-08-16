package com.sutaruhin;

import java.util.List;
import org.springframework.transaction.support.TransactionTemplate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CountryService {


    @Autowired
    private TransactionTemplate transactionTemplate;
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
//        transactionTemplate.executeWithoutResult(status -> {

			Country country = new Country(code, name, population);
			repository.save(country);

			if(code.equals("AGO")) {
				throw new IllegalArgumentException("人口がマイナスです");
			}

//        });
	}

	public void delete(String code) {

		repository.deleteById(code);

	}

}
