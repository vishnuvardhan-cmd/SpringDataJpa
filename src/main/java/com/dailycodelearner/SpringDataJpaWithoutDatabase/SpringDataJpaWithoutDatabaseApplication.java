package com.dailycodelearner.SpringDataJpaWithoutDatabase;

import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.OwnerDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.PetDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.service.OwnerService;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.service.PetService;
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
    private final PetService petService;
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
                        int ownerId = InputUtil.acceptOwnerIdToOperate(scanner);
                        OwnerDTO ownerDTO = ownerService.findOwner(ownerId);
                        System.out.println(String.format("Found owner with ownerId %s.", ownerId));
                        System.out.println(ownerDTO);
                        break;
                    case 2:
                        int petId = InputUtil.acceptPetIdToOperate(scanner);
                        PetDTO petDTO = petService.findPet(petId);
                        System.out.println(String.format("Found pet with petId %s.", petId));
                        System.out.println(petDTO);
                        break;
                    case 3:
                        String firstName=InputUtil.acceptOwnerInitialsToOperate(scanner);
                        List<OwnerDTO> ownerDTOList=ownerService.findAllOwnersByFirstNameInitials(firstName);
                        System.out.println("There are "+ownerDTOList.size()+" owners whose name startswith "+
                                firstName);
                        ownerDTOList.forEach(System.out::println);
                        break;
                    case 4:
                        petId = InputUtil.acceptPetIdToOperate(scanner);
                        ownerDTO=ownerService.findOwnerByPetId(petId);
                        System.out.println("Owner has been fetched successfully");
                        System.out.println(ownerDTO);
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
