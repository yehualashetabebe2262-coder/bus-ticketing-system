public class Admin {
    private String userName ;
    private String password ;

    Admin(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }
    public String getPassword() {return password;}
    public String toFileString(){
        return userName + "," + password ;
    }

    public static Admin fromFileString(String line) {
        String[] data = line.split(",");
        if (data.length < 2) return null;
        return new Admin(data[0].trim(), data[1].trim());
    }

}