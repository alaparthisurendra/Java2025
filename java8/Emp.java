package java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Emp {

    String empName;
    String deptName;
    Integer age;
    double salary;

    public Emp(String empName, String deptName, Integer age, double salary) {
        this.empName = empName;
        this.deptName = deptName;
        this.age = age;
        this.salary = salary;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "empName='" + empName + '\'' +
                ", deptName='" + deptName + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }



    public static void main(String[] args){
        List<Emp> empList = Arrays.asList(new Emp("surendra", "IT", 22, 50000),
                new Emp("sindhu", "HR", 29, 3000),
                new Emp("shiva", "IT", 28, 2226622),
                new Emp("vamshi", "Support", 39, 96000),
                new Emp("shekar", "Support", 33, 90000));

       Map<String, List<Emp>> empMap = empList.stream().collect(Collectors.groupingBy(emp -> emp.getDeptName()));
       System.out.println(empMap);

       empList.stream().collect(Collectors.groupingBy( e -> e.deptName, Collectors.maxBy(Comparator.comparingDouble(e -> e.salary)))).forEach((k, v) -> System.out.println(k +"--"+v)
                                                                                                                                               );
    }
}
