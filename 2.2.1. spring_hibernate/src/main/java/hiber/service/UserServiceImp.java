package hiber.service;

import hiber.dao.UserDao;
import hiber.dao.UserDaoImp;
import hiber.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class UserServiceImp implements UserService {

   @Autowired
   private UserDaoImp userDaoImp;

   @Transactional
   @Override
   public void add(User user) {
      userDaoImp.add(user);
   }

   @Transactional(readOnly = true)
   @Override
   public List<User> listUsers() {
      return userDaoImp.listUsers();
   }
   @Transactional
   @Override
   public void clear() {
      userDaoImp.clear();
   }
   @Transactional(readOnly = true)
   @Override
   public User getUserByCarModelAndSeries(String model, int series) {
      return userDaoImp.getUserByCarModelAndSeries(model, series);
   }


}
