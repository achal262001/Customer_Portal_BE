package com.example.Custmore;

import com.example.Custmore.entity.Category;
import com.example.Custmore.entity.Department;
import com.example.Custmore.entity.Environment;
import com.example.Custmore.entity.Module;
import com.example.Custmore.entity.ProjectStatus;
import com.example.Custmore.entity.Role;
import com.example.Custmore.entity.Severity;
import com.example.Custmore.entity.TicketStatus;
import com.example.Custmore.repository.*;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustmoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustmoreApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(
            TicketStatusRepository ticketStatusRepo,
            ProjectStatusRepository projectStatusRepo,
            SeverityRepository severityRepo,
            CategoryRepository categoryRepo,
            ModuleRepository moduleRepo,
            EnvironmentRepository environmentRepo,
            DepartmentRepository departmentRepo,
            RoleRepository roleRepo
    ) {
        return args -> {
            if (ticketStatusRepo.count() == 0) {
                ticketStatusRepo.saveAll(List.of(
                        TicketStatus.builder().name("Open").build(),
                        TicketStatus.builder().name("In Progress").build(),
                        TicketStatus.builder().name("Resolved").build(),
                        TicketStatus.builder().name("Closed").build()
                ));

                projectStatusRepo.saveAll(List.of(
                        ProjectStatus.builder().name("Not Started").build(),
                        ProjectStatus.builder().name("In Progress").build(),
                        ProjectStatus.builder().name("Completed").build(),
                        ProjectStatus.builder().name("On Hold").build()
                ));

                severityRepo.saveAll(List.of(
                        Severity.builder().levelCode("LOW").label("Low").build(),
                        Severity.builder().levelCode("MEDIUM").label("Medium").build(),
                        Severity.builder().levelCode("HIGH").label("High").build(),
                        Severity.builder().levelCode("CRITICAL").label("Critical").build()
                ));

                categoryRepo.saveAll(List.of(
                        Category.builder().name("Bug").build(),
                        Category.builder().name("Feature Request").build(),
                        Category.builder().name("Enhancement").build(),
                        Category.builder().name("Support").build()
                ));

                moduleRepo.saveAll(List.of(
                        Module.builder().name("General").build(),
                        Module.builder().name("Frontend").build(),
                        Module.builder().name("Backend").build(),
                        Module.builder().name("Database").build(),
                        Module.builder().name("API").build()
                ));

                environmentRepo.saveAll(List.of(
                        Environment.builder().name("Development").build(),
                        Environment.builder().name("Staging").build(),
                        Environment.builder().name("Production").build(),
                        Environment.builder().name("Testing").build()
                ));

                departmentRepo.saveAll(List.of(
                        Department.builder().name("Engineering").build(),
                        Department.builder().name("QA").build(),
                        Department.builder().name("Support").build(),
                        Department.builder().name("Management").build()
                ));

                roleRepo.saveAll(List.of(
                        Role.builder().roleName("Admin").description("System administrator").build(),
                        Role.builder().roleName("Manager").description("Project manager").build(),
                        Role.builder().roleName("Developer").description("Software developer").build(),
                        Role.builder().roleName("Tester").description("QA tester").build()
                ));

                System.out.println("Seed data inserted successfully.");
            }
        };
    }
}
