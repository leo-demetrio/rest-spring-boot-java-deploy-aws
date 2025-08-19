package br.com.springnaaws.repository;

import br.com.springnaaws.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PersonRepository  extends JpaRepository<Person, Long> {
}
