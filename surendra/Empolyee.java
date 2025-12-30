package surendra;

import java.util.List;

public class Empolyee {

    private String name;
    private String address;
    private Integer age;
    private Double salary;
    private Double experience;

    private List<String> skills;

    public Empolyee(){

    }

    public Empolyee(String name, String address, Integer age, Double salary, Double experience, List<String> skills) {
        this.name = name;
        this.address = address;
        this.age = age;
        this.salary = salary;
        this.experience = experience;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Double getExperience() {
        return experience;
    }

    public void setExperience(Double experience) {
        this.experience = experience;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    @Override
    public String toString() {
        return "Empolyee{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", experience=" + experience +
                ", skills=" + skills +
                '}';
    }
}
