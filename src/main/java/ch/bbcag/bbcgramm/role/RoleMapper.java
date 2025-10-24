package ch.bbcag.bbcgramm.role;

public class RoleMapper {

    public static RoleDTO toDTO(Role role) {
        RoleDTO dto = new RoleDTO();
        dto.setId(role.getId());
        dto.setName(role.getName());
//        dto.setAuthority(role.getAuthority());
        dto.setAssignedPersons(role.getAssignedPersons());
        return dto;
    }

    public static Role fromDTO(RoleDTO dto) {
        Role role = new Role();
        role.setId(dto.getId());
        role.setName(dto.getName());
//        role.setAuthority(dto.getAuthority());
        role.setAssignedPersons(dto.getAssignedPersons());
        return role;
    }
}
