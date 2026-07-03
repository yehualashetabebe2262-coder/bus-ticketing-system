public class User {

    private String username;
    private String password;
    private String fullName;
    private String phoneNumber;

    public User(String username, String password, String fullName, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getPhoneNumber() { return phoneNumber; }

    public String toFileString() {
        return username + "," + password + "," + fullName + "," + phoneNumber;
    }

    public static User fromFileString(String line) {
        String[] data = line.split(",");
        if (data.length < 4) return null;
        return new User(data[0].trim(), data[1].trim(), data[2].trim(), data[3].trim());
    }
}
