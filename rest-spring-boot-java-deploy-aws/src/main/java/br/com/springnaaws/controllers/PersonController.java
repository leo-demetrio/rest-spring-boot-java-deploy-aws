package br.com.springnaaws.controllers;


import br.com.springnaaws.model.Person;
import br.com.springnaaws.services.PersonServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private PersonServices service;
    private Logger logger = Logger.getLogger(PersonServices.class.getName());

    @RequestMapping(
            value = "/{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Person findById(@PathVariable("id") Long id) {
       return service.findById(id);
    }

    @RequestMapping()
    public List<Person> findAll() {
        return service.findAll();
    }

    @RequestMapping(
            method = RequestMethod.POST,
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Person create(@RequestBody Person person) {
        logger.info("Methodo post");
        return service.create(person);
    }

    @RequestMapping(
            method = RequestMethod.PUT,
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Person update(@RequestBody Person person) {
        logger.info("Update put");
        return service.create(person);
    }
    @RequestMapping(
            value = "/{id}",
            method = RequestMethod.DELETE
    )
    public void deleteById(@PathVariable("id") Long id) {
        service.delete(id);
    }

}
