import com.khafaja.rentalapp.*;

import static java.lang.IO.println;


void main() {
    MembershipService membershipService = new MembershipService();
    RentalService rentalService = new RentalService();
    Scanner sc = new Scanner(System.in);
    System.out.println("*** Welcome to my car rental application ***");

    while (true) {
        System.out.println("Choose an option:");
        System.out.println("1. Member menu");
        System.out.println("2. Rent a car");
        System.out.println("3. End rental");
        System.out.println("4. see Total revenue");
        System.out.println("5. Quit");

        int choice = sc.nextInt();

        if (choice == 1) {
            while (true) {
                System.out.println("What would you like to do?");
                System.out.println("1. Add member");
                System.out.println("2. Modify member");
                System.out.println("3. Search member");
                System.out.println("4. Go back to main menu");

                int choice2 = sc.nextInt();

                if (choice2 == 1) {
                    System.out.println("Please enter your name");
                    String name = sc.next();
                    System.out.println("Please enter your status");
                    String status = sc.next();
                    membershipService.addMember(name, status);
                    System.out.println("Member added successfully!");
                }
                if (choice2 == 2) {
                    System.out.println("Which member would you like to modify, please enter members ID");
                    int id = sc.nextInt();
                    System.out.println("Please enter new status");
                    String status = sc.next();
                    membershipService.modifyMemberById(id, status);
                }
                if (choice2 == 3) {
                    System.out.println("Enter search query");
                    String query = sc.next();
                    List<Member> searchResult = membershipService.searchMember(query);

                    println("Result");
                    if (searchResult.isEmpty()) {
                        System.out.println("No members found");
                    }
                    for (Member member : searchResult) {
                        println(member);
                    }
                }
                if (choice2 == 4) {
                    break;
                }
            }


        }

        if (choice == 2) {
            while (true) {
                System.out.println("1. start Rental");
                System.out.println("2. Go back to main menu");
                int choice2 = sc.nextInt();
                if (choice2 == 1) {
                    System.out.println("please enter your ID");
                    int memberId = sc.nextInt();

                    System.out.println("Please enter what car you would like to rent");

                    for (Item item : Inventory.getAllItems()) {
                        println(item);

                    }
                    int carChoice = sc.nextInt();

                    System.out.println("For how many days would you like to rent the car");
                    int days = sc.nextInt();

                    rentalService.startRental(memberId, carChoice, days);
                    System.out.println("Rental started successfully!");
                }
                if (choice2 == 2) {
                    break;
                }

                if (choice2 < 1 || choice2 > 2) {
                    System.out.println("Invalid Choice!");
                }
            }

        }

        if (choice == 3) {
            while (true) {
                System.out.println("1. End Rental");
                System.out.println("2. Go back to main menu");
                int choice2 = sc.nextInt();

                if (choice2 == 1) {
                    System.out.println("Please enter your ID");
                    int memberId = sc.nextInt();
                    rentalService.endRental(memberId);
                    System.out.println("Rental ended successfully!");

                }
                if (choice2 == 2) {
                    break;
                }
            }

        }

        if (choice == 4) {
            double totalRevenue = rentalService.calculateTotalRevenue();
            System.out.println("Total Revenue = " + totalRevenue);
        }
        if (choice == 5) {
            break;
        }

        if (choice < 1 || choice > 5) {
            println("Invalid choice");
        }
    }
}
