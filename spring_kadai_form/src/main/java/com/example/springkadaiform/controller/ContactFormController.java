package com.example.springkadaiform.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.springkadaiform.form.ContactForm;

import jakarta.validation.Valid;

@Controller
public class ContactFormController {
	
	@GetMapping("/contact")
	public String contactForm(Model model) {
           // フォームクラスのインスタンスを取り出す
           model.addAttribute("contactForm", new ContactForm());      
		   return "contactFormView";
	}
	
	//確認画面に渡す
	@PostMapping("/contact/confirm")
	public String confirm(@Valid ContactForm contactForm, BindingResult result, Model model) {
		//もしバリテーションに問題があったら元の画面に
		if(result.hasErrors()) {
			return "contactFormView";
		}
		//バリテーションに問題がなければ確認画面へ
		model.addAttribute("contactForm",contactForm);
		return "confirmView";
		}
	
}
