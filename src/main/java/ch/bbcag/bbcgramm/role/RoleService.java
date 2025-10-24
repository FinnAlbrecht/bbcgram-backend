package ch.bbcag.bbcgramm.role;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RoleService {

    RoleRepository roleRepository;

    @Autowired
    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Transactional
    public Role create(Role role) {
        return roleRepository.save(role);
    }

    public Role findById(Integer id) {
        return roleRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    public void deleteById(Integer id) {
        roleRepository.deleteById(id);
    }

    private void mergeRole(Role existingRole, Role changingRole) {
        Map<String, List<String>> errors = new HashMap<>();

        if (changingRole.getId() != null) {
            existingRole.setId(changingRole.getId());
        }

//        if (changingRole.getAuthority() != null) {
//            existingRole.setAuthority(changingRole.getAuthority());
//        }

        if (changingRole.getName() != null) {
            existingRole.setName(changingRole.getName());
        }

        if (changingRole.getAssignedPersons() != null) {
            existingRole.setAssignedPersons(changingRole.getAssignedPersons());
        }
    }


    public Role update(Role changingRole, Integer id) {
        Role existingRole = findById(id);
        mergeRole(existingRole, changingRole);
        roleRepository.save(existingRole);
        return existingRole;
    }
}
