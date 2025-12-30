package Interview;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Student {

    private String name;

    private String gender;

    private List<String> games;

    private long marks;

    public Student(String name, String gender, List<String> games, long marks) {
        this.name = name;
        this.gender = gender;
        this.games = games;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<String> getGames() {
        return games;
    }

    public void setGames(List<String> games) {
        this.games = games;
    }


    public void setMarks(long marks){
        this.marks = marks;
    }

    public long getMarks(){
        return marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", games=" + games +  '\'' +
                  ", marks=" + marks + '\''+
                '}';
    }

    public static void main(String[] args){
        System.out.println(getStudentDetails());
        List<Student> studentList =  getStudentDetails();
       // studentList.stream().map(e -> e.getGames()).flatMap(Collection::stream).distinct().collect(Collectors.toList()).forEach(System.out::println);
        System.out.println("========");
        List<String> list= studentList.stream().flatMap(e -> e.getGames().stream()).distinct().collect(Collectors.toList());
         System.out.println(list);
    }

    public static List<Student> getStudentDetails() {
        Student student1 = new Student("mani", "male", Arrays.asList("swimming", "cricket"),35);
        Student student2 = new Student("karthika", "female",Arrays.asList("footbal", "cricket"),71);
        Student student3 = new Student("praise", "female", Arrays.asList("volleyball", "cricket"), 58);
        Student student4 = new Student("karthi", "male", Arrays.asList("basket", "gymnastics"),44);
        Student student5 = new Student("kannan", "male", Arrays.asList("basket", "dancing"),99);
        Student student6 = new Student("raji", "female", Arrays.asList("kabadi", "cricket"),89);
        List<Student> studentList = Arrays.asList(student1, student2, student3, student4, student5, student6);
        return studentList;
    }
}
