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
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.List;

@SpringBootApplication
@EnableScheduling
public class CustmoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustmoreApplication.class, args);
    }

}
