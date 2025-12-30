package Interview;

public class Empolyee {

    private Long Eid;

    private String Name;

    private String Location;

    public Empolyee(Long eid, String name, String location) {
        Eid = eid;
        Name = name;
        Location = location;
    }

    public Long getEid() {
        return Eid;
    }

    public void setEid(Long eid) {
        Eid = eid;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String location) {
        Location = location;
    }

    @Override
    public String toString() {
        return "Empolyee{" +
                "Eid=" + Eid +
                ", Name='" + Name + '\'' +
                ", Location='" + Location + '\'' +
                '}';
    }
}
