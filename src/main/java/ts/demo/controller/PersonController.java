package ts.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import ts.demo.model.Person;
import ts.demo.service.PersonService;

@Controller
public class PersonController{
    private final PersonService personService;

    public PersonController(PersonService personService){
        this.personService=personService;
    }

    @GetMapping("/people")
    public String getPeople(Model model){
        model.addAttribute("people",personService.getPeople());
        return "people";
    }

    @GetMapping("/people/{id}")
    public String getPerson(@PathVariable int id, Model model){
        model.addAttribute("person",personService.getPerson(id));
        model.addAttribute("id",id);
        return "person";
    }

    @GetMapping("/people/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "add-person";
    }

    @PostMapping("/people/add")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}