package HomeTask;

public class Main {
    public static void main(String[] args) {
        Student stdXalil= new Student(1472,"Xalil Huseynov");
        Student stdAygun= new Student(7012,"Aygun Memmedov");
        Student stdElmir = new Student(9368,"Elmir Malikov");
        Student stdRamal = new Student(9368,"Ramal Ramalov");


        stdXalil.addGrade("Math",90);
        stdXalil.addGrade("Music",78);
        stdXalil.addGrade("English",66);

        stdElmir.addGrade("Math",73);
        stdElmir.addGrade("Biology",78);
        stdElmir.addGrade("Russian",61);
        stdElmir.addGrade("Literature",55);

        stdAygun.addGrade("Russian",87);
        stdAygun.addGrade("Chemistry",93);
        stdAygun.addGrade("Music",81);

        System.out.println("\nAverage score of "+stdXalil.getFullName()+ " : "+stdXalil.getAverageGrade());
        System.out.println("Average score of "+stdElmir.getFullName()+ " : "+stdElmir.getAverageGrade());
        System.out.println("Average score of "+stdAygun.getFullName()+ " : "+stdAygun.getAverageGrade()+"\n");


        StudentSystem studentSystem = new StudentSystem();
        studentSystem.addStudent(stdXalil);
        studentSystem.addStudent(stdAygun);
        studentSystem.addStudent(stdElmir);
        studentSystem.addStudent(stdRamal);

        studentSystem.printAllStudents();

        System.out.println("Result of findByStudentId : "+studentSystem.findStudentById(1010));
        System.out.println("Result of findByStudentId : "+studentSystem.findStudentById(9368));

        System.out.println("\nTop performer : "+studentSystem.getTopPerformer().getFullName()+" | Score : "+studentSystem.getTopPerformer().getAverageGrade());

    }
}
