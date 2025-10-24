package ch.bbcag.bbcgramm.security;


import ch.bbcag.bbcgramm.person.Person;
import ch.bbcag.bbcgramm.person.PersonRepository;
import ch.bbcag.bbcgramm.role.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;


/**
 * Is used by AuthenticationManager for authenticate method
 */
@Service
public class BbcUserDetailsService implements UserDetailsService {

    private final PersonRepository personRepository;

    public BbcUserDetailsService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Person> optPerson = personRepository.findByEmail(username);

        if (optPerson.isPresent()) {
            Person person = optPerson.get();
            Set<GrantedAuthority> grantedAuthorities = new HashSet<>();

            for (Role role : person.getAssignedRoles()) {
                grantedAuthorities.add(new SimpleGrantedAuthority(role.getName()));
            }
            return new User(person.getEmail(), person.getPassword(), grantedAuthorities);
        } else {
            throw new UsernameNotFoundException(username);
        }
    }

}
