package ch.bbcag.bbcgramm.person;

import ch.bbcag.bbcgramm.role.Role;
import ch.bbcag.bbcgramm.role.RoleRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PersonService implements UserDetails {

    private static final Logger log = LoggerFactory.getLogger(PersonService.class);
    private final PasswordEncoder passwordEncoder;
    private static final String DEFAULT_ROLE = "USER";
    private final RoleRepository roleRepository;

    private final PersonRepository personRepository;


    public PersonService(PasswordEncoder passwordEncoder, RoleRepository roleRepository, PersonRepository personRepository) {
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.personRepository = personRepository;
    }


    public Person findById(Integer id) {
        return personRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    public Person findByEmail(String name) {
        return personRepository.findByEmail(name).orElseThrow(EntityNotFoundException::new);
    }

    public List<Person> findAll() {
        return personRepository.findAll();
    }

    public Person create(Person person) {
        person.setPassword(passwordEncoder.encode(person.getPassword()));
        return personRepository.save(person);
    }

    public void deleteById(Integer id) {
        personRepository.deleteById(id);
    }


    public Person update(Person person, Integer id) {
        Person existingPerson = this.findById(id);
        mergePerson(existingPerson, person);
        return personRepository.save(existingPerson);
    }

    private void mergePerson(Person existingPerson, Person changingPerson) {
        Map<String, List<String>> errors = new HashMap<>();

        if (changingPerson.getPassword() != null) {
            if (StringUtils.isNotBlank(changingPerson.getPassword())) {
                existingPerson.setPassword(changingPerson.getPassword());
            } else {
                errors.put("password", List.of("Password must not be empty."));
            }
        }
        if (changingPerson.getEmail() != null) {
            if (StringUtils.isNotBlank(changingPerson.getEmail())) {
                existingPerson.setEmail(changingPerson.getEmail());
            } else {
                errors.put("email", List.of("email must not be empty"));
            }
        }

        if (changingPerson.getBio() != null) {
            if (StringUtils.isNotBlank(changingPerson.getBio())) {
                existingPerson.setBio(changingPerson.getBio());
            } else {
                errors.put("bio", List.of("Bio must not be empty"));
            }
        }

        if (changingPerson.getCompany() != null) {
            if (!changingPerson.getCompany().isBlank()) {
                existingPerson.setCompany(changingPerson.getCompany());
            } else {
                errors.put("company", List.of("Company must not be empty"));
            }
        }

        if (changingPerson.getName() != null) {
            if (!changingPerson.getName().isBlank()) {
                existingPerson.setName(changingPerson.getName());
            } else {
                errors.put("name", List.of("name must not be empty"));
            }
        }

        if (changingPerson.getPicture() != null) {
            if (!changingPerson.getPicture().isBlank()) {
                existingPerson.setPicture(changingPerson.getPicture());
            } else {
                errors.put("Picture", List.of("Picture must not be empty"));
            }
        }


    }

    @Transactional
    public Person signUp(String email, String password) {
        Person newPerson = new Person();
        newPerson.setEmail(email);
        newPerson.setPassword(passwordEncoder.encode(password));
        Role userRole = roleRepository.findByName(DEFAULT_ROLE);
        newPerson.getAssignedRoles().add(userRole);
        personRepository.save(newPerson);
        return newPerson;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public String getPassword() {
        return null;
    }

    @Override
    public String getUsername() {
        return null;
    }

    public List<Person> getAllFollower(Integer userId) {
        Set<Person> followers = findById(userId).getFollowers();
        List<Person> followersList = new ArrayList<>();

        if (!followers.isEmpty()) {
            followersList.addAll(followers);
        }

        return followersList;
    }

    public void follow(FollowDTO followDTO) {
        Set<Person> followers = new HashSet<>();
        Person follower = findById(followDTO.getFollowerId());
        followers.add(follower);
        Person followedUser = findById(followDTO.getFollowedUserId());

        if (followedUser.getFollowers() != null) {
            followers.addAll(followedUser.getFollowers());
        }

        followedUser.setFollowed(followers);

        personRepository.save(followedUser);
        personRepository.save(follower);
    }

    public void unFollow(FollowDTO followDTO) {
        Person person = findById(followDTO.getFollowedUserId());
        person.getFollowed().removeIf(p -> p.getId().equals(followDTO.getFollowerId()));
        personRepository.save(person);
    }


}