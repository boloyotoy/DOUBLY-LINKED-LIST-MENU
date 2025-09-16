import java.util.Scanner;
public class Menu {
 
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        IntlyDouble list = new IntlyDouble();
        int command;


        String name="";
        String address="";
        int age=0;

     
        do{
            System.out.println("\nApplication Menu");
             System.out.println("------------------------------");
             System.out.println("[1] - Add Candidate");
             System.out.println("[2] - Accept Candidate");
             System.out.println("[3] - Cancel Candidate");
             System.out.println("[4] - Promote Candidate");
             System.out.println("[5] - Acceptance Sequence");
             System.out.println("[6] - Cancellation Sequence");
             System.out.println("[0] - Exit");
             System.out.println("------------------------------");
             System.out.print("Enter Command: ");
             try {
                 command = sc.nextInt();
                 sc.nextLine();
             } catch (java.util.InputMismatchException e) {
                 System.out.println("Imong ge pindot kay dili number. Pag balik og input og number. ");
                 sc.nextLine();
                 command = -1;
             }
         

             switch (command) {
                case 1:

                
                System.out.print("Name: ");
                 name = sc.nextLine();

                System.out.print("Age: ");
                 age = sc.nextInt();

                 sc.nextLine();

                System.out.print("Address: ");
                 address = sc.nextLine();


                list.addCandidate(name, age, address);
                break;

                case 2:

            
                list.acceptCandidate();
                break;

                
                case 3:

                list.cancelCandidate(name, address, age);
                break;




                case 4:

                 System.out.print("Name: ");
                 String pangalan = sc.nextLine();

                 list.promoteCandidate(pangalan);


                break;


                case 5:

                list.acceptanceSequence(name, address, age);
                break;


                case 6:
                list.cancellationSequence(name, address, age);
                break;

                    
                
                case 0:

                System.out.println("Exiting Application...");
             
                break;
             
                default:
                System.out.println("Dili mao imong ge input, please type - 0-6.");
                break;

             }
        } while(command !=0);
        sc.close();
    }

}

    
