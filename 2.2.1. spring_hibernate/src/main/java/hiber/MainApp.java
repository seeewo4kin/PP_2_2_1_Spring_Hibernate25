package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      userService.clear();

      userService.add(new User("User1", "Lastname1", "user1@mail.ru", new Car("Impreza", 321)));
      userService.add(new User("User2", "Lastname2", "user2@mail.ru", new Car("Vesta", 3214)));
      userService.add(new User("User3", "Lastname3", "user3@mail.ru", new Car("Phantom", 3221)));
      userService.add(new User("User4", "Lastname4", "user4@mail.ru", new Car("Granta", 32111)));
      userService.add(new User("User4", "Lastname4", "user4@mail.ru", new Car("Largus", 32651)));

      List<User> users = userService.listUsers();
      for (User user : users) {
         System.out.println("Id = "+user.getId());
         System.out.println("First Name = "+user.getFirstName());
         System.out.println("Last Name = "+user.getLastName());
         System.out.println("Email = "+user.getEmail());
         System.out.println("Car = "+user.getCar().getModel() + " " + user.getCar().getSeries());
         System.out.println();
      }

      System.out.println(userService.getUserByCarModelAndSeries("Impreza", 321));
      System.out.println(userService.getUserByCarModelAndSeries("Vesta", 3214));
      System.out.println(userService.getUserByCarModelAndSeries("Impreza", 3214));

      context.close();
   }
}
