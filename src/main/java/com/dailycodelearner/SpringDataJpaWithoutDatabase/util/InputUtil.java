package com.dailycodelearner.SpringDataJpaWithoutDatabase.util;




import java.util.Scanner;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * @author abhishekvermaa10
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class InputUtil {

    public static int acceptMenuOption(Scanner scanner) {
        System.out.println("Press 1 to fetch all owner.");
        System.out.println("Press 2 to fetch all owner by sorting .");
        System.out.println("Press 3 to fetch all owner by pagination.");
        System.out.println("Press 4 to fetch all owner by pagination and sorting.");

        int menuOption = scanner.nextInt();
        if (menuOption >= 1 && menuOption <= 4) {
            return menuOption;
        } else {
            System.out.println("Invalid option entered.");
            return acceptMenuOption(scanner);
        }
    }

    public static boolean wantToContinue(Scanner scanner) {
        System.out.println("Press Y to continue and N to exit.");
        char choice = scanner.next().toUpperCase().charAt(0);
        return 'Y' == choice;
    }

    public static String acceptSortingParameter(Scanner scanner){
        System.out.println("Enter sorting parameter:");
        String sortingParameter=scanner.next();
        return sortingParameter;
    }

    public static boolean wantToSortByDescendingOrder(Scanner scanner){
        System.out.println("Press D to sort in descending order and A to sort in ascending order");
        char choice=scanner.next().toUpperCase().charAt(0);
        return 'D'==choice;
    }

    public static int acceptPageSizeToOperate(Scanner scanner){
        System.out.println("Enter page size:");
        int pagesize=scanner.nextInt();
        if(pagesize>0){
            return pagesize;
        }else{
            System.out.println("Page size must be greater than 0:");
            return acceptPageSizeToOperate(scanner);
        }
    }

    public static int acceptPageNumberToOperate(Scanner scanner){
        System.out.println("Enter page Number:");
        int pagenumber=scanner.nextInt();
        if(pagenumber>0){
            return pagenumber;
        }else{
            System.out.println("Page number must be greater than 0:");
            return acceptPageNumberToOperate(scanner);
        }
    }

}

