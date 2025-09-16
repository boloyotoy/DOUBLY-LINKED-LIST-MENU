 class IntlyDouble{
    Candidate head, tail;
    int size;



    public IntlyDouble(){
        head = tail = null;
        size = 0;   
    }

public void acceptCandidate() {
    if (head == null) {
        System.out.println("No candidates to accept.");
        return;
    }

    System.out.println(head.name + " of " + head.address + " " + head.age + " years old has been accepted.");

    if (head == tail) {
        head = tail = null;
    } else {
        head = head.next;
        head.prev = null;
    }
}

        public void addCandidate(String name, int age, String address){

            if(head == null){
                head = tail = new Candidate(name, address, age, null, null);
            }else{
                tail.next = new Candidate(name, address, age, null, tail);
                tail = tail.next;
            }
        }

    

    public void cancelCandidate(String name, String address, int age){
        Candidate tmp = head;
        head = head.next;
        tmp.next = null;
        tmp = null;

        
        System.out.println(name + " of " + address + " " + age + " years old has been cancelled.");
    }

   
    public void promoteCandidate(String pangalan){
        Candidate tmp = head;

        if(tmp == null){
            System.out.println("No candidates to promote.");
            return;
        }

        for(tmp = head; tmp!=null && !tmp.name.equals(pangalan); tmp = tmp.next);

        String pangalans = tmp.name;
        tmp.name = tmp.prev.name;
        tmp.prev.name = pangalans;

        String lugar = tmp.address;
        tmp.address = tmp.prev.address;
        tmp.prev.address = lugar;

        int edad = tmp.age;
        tmp.age = tmp.prev.age;
        tmp.prev.age = edad;

        System.out.printf("\n%s of %s, %d has been promoted.\n", tmp.prev.name, tmp.prev.address, tmp.prev.age);
    }


    public void acceptanceSequence(String name, String address, int age) {

        int num = 1;
        for(Candidate tmp = head; tmp != null; tmp = tmp.next) {
            System.out.printf("%d. %s of %s, %d years old\n", num++, tmp.name, tmp.address, tmp.age);
        }
    }


    public void cancellationSequence(String name, String address, int age) {
    int num = 1;
    for (Candidate tmp = tail; tmp != null; tmp = tmp.prev) {
        System.out.printf("%d. %s of %s, %d years old\n", num++, tmp.name, tmp.address, tmp.age);
    }
}
    


}