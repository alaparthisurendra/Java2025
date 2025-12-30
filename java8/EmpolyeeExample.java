package java8;

import java.util.*;
import java.util.stream.Collectors;

public class EmpolyeeExample {

    public static void main(String[] args){
        List<Empolyee> emplist = Arrays.asList(new Empolyee("surendra",29,"hyderabad", 25000),
                new Empolyee("venu", 31, "Hyderabad", 50000),
         new Empolyee("Anil", 22, "Bangalore", 34000));

         List<Empolyee> emp1 = emplist.stream().sorted(Comparator.comparing(Empolyee::getAge)).collect(Collectors.toList());

         System.out.println(emp1);

        List<Empolyee> emp2 =  emplist.stream().sorted(Comparator.comparingDouble(Empolyee::getSalary).reversed().thenComparing(Empolyee::getAge)).collect(Collectors.toList());
        System.out.println(emp2);

        Map<Double, List<Empolyee>> high = emplist.stream().collect(Collectors.groupingBy(Empolyee::getSalary));

        //empList.stream().collect(Collectors.groupingBy(Empolyee::getSalary)).reversed().skip(3).collect(Collectors.toList());

System.out.println("======================");
        Optional<Empolyee> e = emplist.stream().sorted(Comparator.comparing(Empolyee::getSalary).reversed()).skip(1).findFirst();
        System.out.println(e.get());
    }
}
