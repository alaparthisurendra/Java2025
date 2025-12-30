package surendra;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public class EmpLogic {

    public static void main(String[] args){

        List<Empolyee> empList = new ArrayList<>();
        empList.add(new Empolyee("surendra", "chennai", 25, 00000.00, 6.11, Arrays.asList("Java, SpringBoot")));
        empList.add(new Empolyee("venkatesh", "hyderabad", 21, 50000.0, 8.5, Arrays.asList("AWS", "Jenkins")));
        empList.add(new Empolyee("saiphany", "Bangalore", 27, 80000.0, 7.5, Arrays.asList("Sql", "IAM")));
        empList.add(new Empolyee("Siva", "Hyderabad", 26, 60000.0, 9.5, Arrays.asList("LINUX", "AWS")));
        empList.add(new Empolyee("karthik", "pune", 24, 30000.0, 5.5, Arrays.asList("TALLY")));
        empList.add(new Empolyee("shekar", "Vijayawada", 29, 40000.0, 11.5, List.of("Marketing")));
        empList.add(new Empolyee("Vamshi", "Bangalore", 25, 25000.0, 6.5, Arrays.asList("Networking")));

       // empList.forEach(System.out::println);

        empList.stream().filter(e -> e.getAge() > 25).collect(Collectors.toList()).forEach(System.out::println);

        System.out.println("=========================================");
        empList.stream().filter(e -> e.getSkills().size() > 1 && e.getSalary() > 55000).collect(Collectors.toList()).forEach(System.out::println);

        System.out.println("{{FIlter Map}}");

        /*List<String> skillsList = empList.stream().flatMap(e -> e.getSkills().stream()).collect(Collectors.toList());
        System.out.println("skillsList:"+skillsList);

        System.out.println("AvergaeSalary:"+empList.stream().mapToDouble(Empolyee::getSalary).average().getAsDouble());

        Double salary = empList.stream().mapToDouble(Empolyee::getSalary).average().getAsDouble();

        BigDecimal averageSalary = BigDecimal.valueOf(salary).setScale(2, RoundingMode.HALF_DOWN);

        System.out.println("averageSalary with Rounding:"+averageSalary);*/

        System.out.println("==============");

        //empList.stream().sorted(Comparator.comparing(Empolyee::getAddress)).collect(Collectors.toList()).forEach(System.out::println);


        Map<String, List<Empolyee>> empMap = empList.stream().collect(Collectors.groupingBy(Empolyee::getAddress));
       // System.out.println(empMap);

        /*Map<Boolean, Long> emap= empList.stream().collect(Collectors.partitioningBy(e -> e.getSalary() > 35000, Collectors.counting()));
        System.out.println(emap);

         Map<Boolean, Double>  dmap = empList.stream().collect(Collectors.partitioningBy(e -> e.getAddress().equalsIgnoreCase("bangalore"), Collectors.summingDouble(Empolyee::getSalary)));
         System.out.println(dmap);*/

        System.out.println("Empolyeee==============");

        empList.stream().map(e -> e.getSalary() <= 30000 ?  new Empolyee(e.getName(), e.getAddress(),  e.getAge(),
                 e.getSalary() + 10000.0, e.getExperience(), e.getSkills()) : e).
                 collect(Collectors.toList()).forEach(System.out::println);

        System.out.println("Display onlychanged Empolyee Values");

        empList.stream().filter(e -> e.getSalary() <= 30000).map(e -> new Empolyee(e.getName(), e.getAddress(), e.getAge(),
                e.getSalary() > 0 ? e.getSalary()+ 50000.0 : 100.00 , e.getExperience(), e.getSkills())).collect(Collectors.toList()).forEach(System.out::println);



    }
}
