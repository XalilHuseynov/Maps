package HomeTask;

import java.util.HashMap;
import java.util.Map;

public class StudentSystem {
    private Map<Integer,Student> students;

    public StudentSystem() {
        this.students = new HashMap<>();
    }

    public void addStudent(Student student){
        if(students.containsKey(student.getStudentId())){
            System.out.println(student.getFullName()+" is not added to system... This ID belongs to : "+students.get(student.getStudentId()));
        }else{
            students.put(student.getStudentId(),student);
            System.out.println(student.getFullName()+" is added to system");
        }
    }

    public Student findStudentById(int studentId){
        for(Map.Entry<Integer,Student>entry : students.entrySet()){
            Integer id = entry.getKey();
            if(id==studentId){
                return entry.getValue();
            }
        }
        return null;
    }

    public void printAllStudents(){
        System.out.println("\nAll student in system : ");
        if(!students.isEmpty()){
            for(Map.Entry<Integer, Student> entry : students.entrySet()){
                Student student  = entry.getValue();
                System.out.println("Id : "+student.getStudentId()+", Student's name : "+student.getFullName()+", Average score : "+student.getAverageGrade());
            }
        }else{
            System.out.println("There are not students in system");
        }
        System.out.println();
    }

    public Student getTopPerformer(){
        //temporaryStudent'i null yaradanda if sertinde muqayise olunmurdu, nullPointerException atirdi
        Student temporaryStudent = new Student(-1,null);
        for(Map.Entry<Integer, Student> entry : students.entrySet()){
            Student student  = entry.getValue();
            if(student.getAverageGrade()>temporaryStudent.getAverageGrade())            {
                temporaryStudent = student;
            }
        }
        return temporaryStudent;
    }


    public Map<Integer, Student> getStudents() {
        return students;
    }

    public void setStudents(Map<Integer, Student> students) {
        this.students = students;
    }


}
