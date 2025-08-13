package com.noelse.recruit.tester.application;

import com.noelse.recruit.tester.domain.User;
import com.noelse.recruit.tester.domain.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService
{

    final UserRepository re;

    public UserService(UserRepository re) {
        this.re = re;
    }

    public List<User> listAll() {
        return re.getAll();
    }

    public User insert(String name, String road, String postcode, String country) throws IllegalAccessException {
        Map<User, User> users = re.getAll().stream().collect(Collectors.toMap(user -> user, user -> user));
        User nU = new User();
        nU.name = name;
        if (country == null) {
            throw new IllegalStateException();
        }
        nU.setAddress(road, postcode, country);
        if (users.containsKey(nU)) {
            throw new IllegalAccessException("ALready has a User");
        }
        re.save(nU);
        return nU;
    }

    public void deleteUserPurchase(String userName, String id)
    {
        User user = re.getUser(userName);
        User.Purchase toDelete = null;
        for (User.Purchase purchase : user.getPurchases()) {
            if (purchase.id() == id) {
                toDelete = purchase;
            }
        }
        user.getPurchases().remove(toDelete);
        re.save(user);
    }

    public User addPurchase(String userName, LocalDate date, Float price, Integer qty)
    {
        User usr = re.getUser(userName);
        usr.addPurchase(UUID.randomUUID().toString(), date, price, qty);
        re.save(usr);
        return usr;
    }
}
