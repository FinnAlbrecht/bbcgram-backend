package ch.bbcag.bbcgramm.role;


import ch.bbcag.bbcgramm.person.Person;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


import java.util.Set;

public class RoleDTO {
    @NotNull(message = "Id can't be null in role")
    private Integer id;
    @NotBlank(message = "Name can't be blank")
    private String name;
    private String authority;

    private Set<Person> assignedPersons;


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

    public String getAuthority() {
        return authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }

    public Set<Person> getAssignedPersons() {
        return assignedPersons;
    }

    public void setAssignedPersons(Set<Person> assignedPersons) {
        this.assignedPersons = assignedPersons;
    }
}
