package refactoring.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String id;
    private final String name;
    private final List<String> grantedCourseIds;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grantedCourseIds = new ArrayList<>();
    }

    public void addAccess(String courseId) {
        grantedCourseIds.add(courseId);
    }

    public List<String> getGrantedCourseIds() {
        return grantedCourseIds;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
