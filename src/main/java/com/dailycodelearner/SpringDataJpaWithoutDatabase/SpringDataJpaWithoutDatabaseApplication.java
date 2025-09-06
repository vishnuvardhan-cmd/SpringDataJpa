package com.dailycodelearner.SpringDataJpaWithoutDatabase;

import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.OwnerDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.service.OwnerService;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.util.InputUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
@RequiredArgsConstructor
@PropertySource("classpath:messages.properties")
public class SpringDataJpaWithoutDatabaseApplication implements CommandLineRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(SpringDataJpaWithoutDatabaseApplication.class);
    private final OwnerService ownerService;
	public static void main(String[] args) {
		SpringApplication.run(SpringDataJpaWithoutDatabaseApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            do {
                System.out.println("Welcome to Petistaan");
                int menuOption = InputUtil.acceptMenuOption(scanner);
                switch (menuOption) {
                    case 1:
                            List<OwnerDTO> ownerDtoList=ownerService.findAllOwners();
                            System.out.println("There are "+ownerDtoList.size()+" owners in the database");
                            ownerDtoList.forEach(System.out::println);
                            break;
                    case 2:
                        String sortingParameter = InputUtil.acceptSortingParameter(scanner);
                        boolean direction = InputUtil.wantToSortByDescendingOrder(scanner);
                        ownerDtoList=ownerService.findAllSortedOwners(sortingParameter, direction);
                        System.out.println("There are "+ownerDtoList.size()+" owners sorted by "+ direction
                               );
                        ownerDtoList.forEach(System.out::println);
                        break;
                    case 3:
                        int pageNumber = InputUtil.acceptPageNumberToOperate(scanner);
                        int pageSize = InputUtil.acceptPageSizeToOperate(scanner);
                        ownerDtoList=ownerService.findAllPaginatedOwners(pageNumber-1, pageSize);
                        System.out.println("Shwoing "+ownerDtoList.size()+" records on page number");
                        ownerDtoList.forEach(System.out::println);
                        break;
                    case 4:
                         sortingParameter = InputUtil.acceptSortingParameter(scanner);
                         direction = InputUtil.wantToSortByDescendingOrder(scanner);
                         pageNumber = InputUtil.acceptPageNumberToOperate(scanner);
                         pageSize = InputUtil.acceptPageSizeToOperate(scanner);

                        ownerDtoList=ownerService.findAllPaginatedAndSortedOwners(pageNumber-1,pageSize,
                                sortingParameter
                        ,direction);
                        System.out.println("Showing "+ownerDtoList.size()+" records on page number "+pageNumber+
                                " sorted by "+sortingParameter);
                        ownerDtoList.forEach(System.out::println);
                        break;
                    default:
                        System.out.println("Invalid option entered.");
                }
            } while (InputUtil.wantToContinue(scanner));
        } catch (Exception exception) {
            LOGGER.error(exception.getMessage(), exception);
        }
    }
}
