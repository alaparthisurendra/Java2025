package Interview;

import java.util.*;
import java.util.stream.Collectors;

public class Interview {

    public static void main(String[] args) {


        List<Empolyee> empolyeeList = new ArrayList<>();
        empolyeeList.add(new Empolyee(100l, "surendra", "Hyderabad"));
        empolyeeList.add(new Empolyee(200l, "SaiPhani", "Bangalore"));
        empolyeeList.add(new Empolyee(300l, "Jagdeesh", "Hyderabad"));

        System.out.println(empolyeeList.stream().sorted(Comparator.comparing(Empolyee::getLocation).reversed()).collect(Collectors.toList()));

       Map<String, List<Empolyee>> emap =  empolyeeList.stream().collect(Collectors.groupingBy(Empolyee::getLocation));
    }
}
