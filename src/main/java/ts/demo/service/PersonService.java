package ts.demo.service;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import ts.demo.model.Person;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService{
    private List<Person> people;

    @PostConstruct
    public void init(){
        people = new ArrayList<>();
        people.add(new Person("Joanna","Nowak"));
        people.add(new Person("Bartlomiej","Kowalski"));
    }

    public List<Person> getPeople(){
        return people;
    }

    public Person getPerson(int index) {
        return people.get(index);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(int index, Person person) {
        people.set(index, person);
    }

    public void removePerson(int index) {
        people.remove(index);
    }
}