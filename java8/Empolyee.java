package java8;

import java.util.Objects;

public class Empolyee {

    public String empolyeeName;
    public Integer age;
    public String address;
    public double salary;

    public Empolyee(String empolyeeName, Integer age, String address, double salary) {
        this.empolyeeName = empolyeeName;
        this.age = age;
        this.address = address;
        this.salary = salary;
    }

    public String getEmpolyeeName() {
        return empolyeeName;
    }

    public void setEmpolyeeName(String empolyeeName) {
        this.empolyeeName = empolyeeName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Empolyee{" +
                "empolyeeName='" + empolyeeName + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                ", salary=" + salary +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Empolyee empolyee = (Empolyee) obj;
        return Double.compare(salary, empolyee.salary) == 0 &&
                Objects.equals(empolyeeName, empolyee.empolyeeName) &&
                Objects.equals(age, empolyee.age) && Objects.equals(address, empolyee.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empolyeeName, age, address, salary);
    }
}
