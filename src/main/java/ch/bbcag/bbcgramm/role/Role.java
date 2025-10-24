package ch.bbcag.bbcgramm.role;

import ch.bbcag.bbcgramm.person.Person;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;

import java.util.Objects;
import java.util.Set;

@Entity
public class Role  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

//    private String authority;

    @ManyToMany(mappedBy = "assignedRoles")
    private Set<Person> assignedPersons;


//    @ManyToOne
//    @JoinColumn(name = "person_id")
//    private Person owner;



    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Role role = (Role) object;
        return Objects.equals(id, role.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }



    public Set<Person> getAssignedPersons() {
        return assignedPersons;
    }

    public void setAssignedPersons(Set<Person> assignedPersons) {
        this.assignedPersons = assignedPersons;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
