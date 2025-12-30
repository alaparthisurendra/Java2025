package java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class LargestNum {

    public static void main(String[] args) {
      /*  List<Integer> list = Arrays.asList(4,2,6,1,5);
        Integer Lval = list.stream().distinct().sorted(Comparator.reverseOrder()).findFirst().orElse(0);
        System.out.println(Lval);*/

       /* Write a  code using java 8 streams to increase the salary of employees by 10000
        whose salaries are less than 20000, preserving the original size of  list*/

        Empolyee e1 = new Empolyee("surendra", 21, "Hyderabad", 75000);
        Empolyee e2 = new Empolyee("Sunil", 23, "Hyderabad", 5000);
        Empolyee e3 = new Empolyee("kiran", 21, "Hyderabad", 8000);
        List<Empolyee> empolyeeList = new ArrayList<>();
        empolyeeList.add(e1);
        empolyeeList.add(e2);
        empolyeeList.add(e3);


        List<Empolyee> e = empolyeeList.stream().map(emp -> emp.getSalary() < 20000 ?
                 new Empolyee(emp.getEmpolyeeName(), emp.getAge(), emp.getAddress(), emp.getSalary() +10000): emp).collect(Collectors.toList());

        System.out.println(e);
    }
}

