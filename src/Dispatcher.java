public class Dispatcher {
    private String name;
    private String phone;
    private String company;

    public Dispatcher(String name, String phone, String company) {
        this.name = name;
        this.phone = phone;
        this.company = company;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String toString() {
        return name + "," + phone + "," + company;
    }

    public static Dispatcher fromString(String line) {
        String[] parts = line.split(",");
        return new Dispatcher(parts[0], parts[1], parts[2]);
    }
}