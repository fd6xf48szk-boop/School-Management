package DAO;

import Model.Staff;
import java.util.*;

public class StaffDAO implements IDAO<Staff> {
    private Map<Integer, Staff> staffMembers = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Staff staff) {
        staff.setId(currentId++);
        staffMembers.put(staff.getId(), staff);
    }
    
    @Override
    public Staff read(int id) {
        return staffMembers.get(id);
    }
    
    @Override
    public void update(Staff staff) {
        if (staffMembers.containsKey(staff.getId())) {
            staffMembers.put(staff.getId(), staff);
        }
    }
    
    @Override
    public void delete(int id) {
        staffMembers.remove(id);
    }
    
    @Override
    public List<Staff> findAll() {
        return new ArrayList<>(staffMembers.values());
    }
    
    public List<Staff> findByRole(String role) {
        List<Staff> result = new ArrayList<>();
        for (Staff staff : staffMembers.values()) {
            if (staff.getRole().equalsIgnoreCase(role)) {
                result.add(staff);
            }
        }
        return result;
    }
}