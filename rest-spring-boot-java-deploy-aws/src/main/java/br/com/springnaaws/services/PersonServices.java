package br.com.springnaaws.services;


import br.com.springnaaws.exception.ResourceNotFoundException;
import br.com.springnaaws.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.com.springnaaws.model.Person;


import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class PersonServices {

    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(PersonServices.class.getName());

    @Autowired
    PersonRepository repository;


    public List<Person> findAll(){
        return repository.findAll();
    }
    public Person findById(Long id) {
       return repository.findById(id)
               .orElseThrow(() -> new ResourceNotFoundException("No records found!!!"));
    }
    public Person create(Person person) {
        return repository.save(person);
    }
    public Person update(Person person) {
        Person entity = repository.findById(person.getId())
                .orElseThrow(() -> new ResourceNotFoundException("No records found!!!"));
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());
        return repository.save(entity);
    }
    public void delete(Long id) {

        logger.info("Delete Persons");
        Person entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No records found!!!"));
        repository.delete(entity);
    }

}
