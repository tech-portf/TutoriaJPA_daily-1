package com.sutaruhin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

@Controller
@RequestMapping("country")
public class CountryController {

    @Autowired
    private PlatformTransactionManager transactionManager;
	@Autowired
	private CountryService service;

	@GetMapping("/list")
	public String getList(Model model) {

		model.addAttribute("countryList", service.getCountryList());

		return "list";
	}

	@GetMapping(value = { "/detail", "/detail/{code}/" })
    public String getCountry(@PathVariable(name = "code", required = false) String code, Model model) {

        Country country = code != null ? service.getCountry(code) : new Country();

        model.addAttribute("country", country);

        return "detail";
    }

	@PostMapping("/detail")
	public String postCountry(@RequestParam String code ,@RequestParam  String name,@RequestParam  int population) {

        TransactionDefinition def = new DefaultTransactionDefinition();
        TransactionStatus status = transactionManager.getTransaction(def);
	    try {
	        service.update(code, name, population);

            transactionManager.commit(status); // 成功したらコミット
	        return "redirect:list";
	    } catch (IllegalArgumentException e) {
            transactionManager.rollback(status); // エラーでロールバック
	    	return "redirect:list";
	    }
	}

	@GetMapping("/delete")
	public String deleteCouontry(Model model) {

		return "delete";
	}

	@PostMapping("/delete")
	public String deleteCouontry(@RequestParam String code) {

		service.delete(code);

		// /listへのgetリクエスト
		return "redirect:list";
	}
}
