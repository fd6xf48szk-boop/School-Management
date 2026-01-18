package DAO;

import Model.Course;
import java.util.*;

public class CourseDAO implements IDAO<Course> {
    private Map<Integer, Course> courses = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Course course) {
        course.setId(currentId++);
        courses.put(course.getId(), course);
    }
    
    @Override
    public Course read(int id) {
        return courses.get(id);
    }
    
    @Override
    public void update(Course course) {
        if (courses.containsKey(course.getId())) {
            courses.put(course.getId(), course);
        }
    }
    
    @Override
    public void delete(int id) {
        courses.remove(id);
    }
    
    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }
    
    public List<Course> findByTeacherId(int teacherId) {
        List<Course> result = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.getTeacher() != null && course.getTeacher().getId() == teacherId) {
                result.add(course);
            }
        }
        return result;
    }
    
    public List<Course> findByGroupId(int groupId) {
        List<Course> result = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.getGroup() != null && course.getGroup().getId() == groupId) {
                result.add(course);
            }
        }
        return result;
    }
    
    public List<Course> findBySubject(String subject) {
        List<Course> result = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.getSubject() != null && course.getSubject().equalsIgnoreCase(subject)) {
                result.add(course);
            }
        }
        return result;
    }
}