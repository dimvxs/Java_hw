package com.dimvxs.list.controller;

import com.dimvxs.list.model.Contact;
import com.dimvxs.list.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller // этот класс является контроллером Spring MVC, который обрабатывает HTTP-запросы
@RequestMapping("/contacts") // базовый URL для всех методов в этом контроллере
public class ContactController {

    @Autowired // автоматическое внедрение экземпляра ContactService в контроллер
    private ContactService contactService;

    /*
    // Вариант через конструктор для внедрения зависимостей
    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }
    */
    
    @GetMapping("/success")
    public String successPage() {
        return "success"; // возвращаем имя шаблона success.html
    }

    @GetMapping // обработка HTTP GET-запроса по URL /contacts
    public String listContacts(Model model) {
        model.addAttribute("contacts", contactService.getAllContacts()); // добавление списка контактов в модель
        return "contact-list"; // возвращение имени шаблона для отображения
    }

    @GetMapping("/add") // обработка GET-запроса по URL /contacts/add
    public String addContactForm(Model model) {
        model.addAttribute("contact", new Contact()); // создание нового объекта Contact и добавление его в модель
        return "contact-form"; // возвращение имени шаблона формы добавления контакта
    }

    @PostMapping("/add") // обработка POST-запроса по URL /contacts/add
    public String addContact(@ModelAttribute Contact contact) {
        contactService.saveContact(contact); // сохранение нового контакта в БД
        return "redirect:/contacts"; // перенаправление на страницу со списком контактов
    }

    @GetMapping("/edit/{id}") // обработка GET-запроса по URL /contacts/edit/{id}
    public String editContactForm(@PathVariable("id") Long id, Model model) {
        Optional<Contact> contact = contactService.getContactById(id); // получение контакта по его id
        if (contact.isPresent()) { // проверка, существует ли контакт
            model.addAttribute("contact", contact.get()); // добавление контакта в модель для редактирования
            return "contact-form"; // возвращение имени шаблона формы редактирования контакта
        } else {
            return "redirect:/contacts"; // если контакт не найден — перенаправление на страницу со списком контактов
        }
    }

    @PostMapping("/edit/{id}") // обработка POST-запроса по URL /contacts/edit/{id}
    public String editContact(@PathVariable("id") Long id, @ModelAttribute Contact contact) {
        contact.setId(id); // установка id контакта для обновления существующего контакта
        contactService.saveContact(contact); // сохранение обновленного контакта в БД
        return "redirect:/contacts"; // перенаправление на страницу со списком контактов
    }

    @GetMapping("/delete/{id}") // обработка GET-запроса по URL /contacts/delete/{id}
    public String deleteContact(@PathVariable("id") Long id) {
        contactService.deleteContact(id); // удаление контакта из базы данных по его id
        return "redirect:/contacts"; // перенаправление на страницу со списком контактов
    }
    @PostMapping("/delete/{id}")
    public String deleteContact1(@PathVariable("id") Long id) {
        contactService.deleteContact(id);
        return "redirect:/contacts"; // перенаправление на страницу успеха
    }

    
}
