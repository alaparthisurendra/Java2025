package java8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class map {
    String studentName;
    Map<String, Integer> marks;

    public map(String studentName, Map<String, Integer> marks) {
        this.studentName = studentName;
        this.marks = marks;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Map<String, Integer> getMarks() {
        return marks;
    }

    public void setMarks(Map<String, Integer> marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "map{" +
                "studentName='" + studentName + '\'' +
                ", marks=" + marks +
                '}';
    }

    public static void main(String[] args) {

        List<map> mapList = Arrays.asList(new map("surendra", Map.of("maths", 99, "social", 89)),
                new map("alaparthi", Map.of("maths", 80, "social", 88, "english", 90)));

         System.out.println(mapList);
        System.out.println("=========================");

         mapList.stream().flatMap(o -> o.getMarks().entrySet().stream()).collect(Collectors.toList()).forEach(System.out::println);

System.out.println("=========================");
        Map<String, Double> avg =
                mapList.stream().flatMap(obj -> obj.getMarks().entrySet().stream()).
                        collect(Collectors.groupingBy(
                                Map.Entry::getKey,
                                Collectors.averagingDouble(Map.Entry::getValue)
         ));

        System.out.println(avg);
    }
}
