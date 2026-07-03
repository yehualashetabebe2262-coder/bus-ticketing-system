public class Person {
    private String name ;
    private String id ;
    private String phoneNumber;

    Person() {}
    Person(String name , String id , String phoneNumber){
       this.name = name ;
       this.id = id ;
       this.phoneNumber = phoneNumber ;
    }
    public void setName(String name){
        this.name = name ;
    }
    public void setId(String id ){
        this.id  = id ;
    }
    public String getName(){
        return name ;
    }
    public String getId(){
        return id ;
    }
    public String getPhoneNumber(){return phoneNumber;}

    public void details() {
        System.out.println(" Name: " + name);
        System.out.println(" ID: " + id);
        System.out.println(" Phone: " + phoneNumber);
    }
}
