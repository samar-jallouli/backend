package com.samar.makeup;

import jakarta.annotation.PostConstruct;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import com.samar.makeup.entities.Brand;
import com.samar.makeup.entities.Makeup;
import com.samar.makeup.entities.Role;
import com.samar.makeup.entities.User;
import com.samar.makeup.service.MakeupService;
import com.samar.makeup.service.UserService;

@SpringBootApplication
public class MakeupApplication implements CommandLineRunner {

    @Autowired
    MakeupService makeupService;

    @Autowired
    UserService userService;

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    

    public static void main(String[] args) {
        SpringApplication.run(MakeupApplication.class, args);
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Override
    public void run(String... args) throws Exception {
        repositoryRestConfiguration.exposeIdsFor(Makeup.class,Brand.class);
    }

   // @PostConstruct
  //  void init_users() {
       // userService.addRole(new Role(null, "ADMIN"));
        //userService.addRole(new Role(null, "AGENT"));
        //userService.addRole(new Role(null, "USER"));
//
  //      userService.saveUser(new User(null, "admin", "123", true, null));
    //    userService.saveUser(new User(null, "samar", "123", true, null));
      //  userService.saveUser(new User(null, "user1", "123", true, null));

        //userService.addRoleToUser("admin", "ADMIN");
        //userService.addRoleToUser("samar", "AGENT");
        //userService.addRoleToUser("samar", "USER");
        //userService.addRoleToUser("user1", "USER");
    //}
}