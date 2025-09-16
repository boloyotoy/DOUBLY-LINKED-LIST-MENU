public class Candidate {
    
    String name;
    int age;
    String address;
    Candidate next, prev;
    public Object data;
    

    public Candidate(String name, String address, int age, Candidate next, Candidate prev) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.next = next;
        this.prev = prev;
    
    }
}
