package HomeTask;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private int studentId;
    private String fullName;
    private Map<String,Integer> grades;


    public Student(int studentId, String fullName) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.grades = new HashMap<>();
    }


    public void addGrade(String subject, int grade){
        grades.put(subject,grade);
    }

    public double getAverageGrade(){
        double allGrades=0;
        if(!grades.isEmpty()){
            for(Map.Entry<String,Integer> entry : grades.entrySet() ){
                Integer score = entry.getValue();
                allGrades+=score;
            }
        }else {
            return 0.0;
        }
        return allGrades/grades.size();
    }



    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Map<String, Integer> getGrades() {
        return grades;
    }

    public void setGrades(HashMap<String, Integer> grades) {
        this.grades = grades;
    }

    @Override
    public String toString() {
        return fullName;
    }
}
