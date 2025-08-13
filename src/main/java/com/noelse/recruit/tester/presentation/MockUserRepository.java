package com.noelse.recruit.tester.presentation;

import com.noelse.recruit.tester.domain.User;
import com.noelse.recruit.tester.domain.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MockUserRepository implements UserRepository
{

    private final List<User> users = new ArrayList<>();

    public MockUserRepository ()
    {
        for (int i = 0; i <10; i++) {
            User user = new User();
            user.setAddress("a" + i, "b" + i, "c" + i );
            users.add(user);
        }
    }


    @Override
    public List<User> getAll()
    {
        return null;
    }

    @Override
    public void save(User nU)
    {
        users.add(nU);
    }

    @Override
    public User getUser(String userName)
    {
        return users.stream().filter(user -> user.getName().equals(userName)).findFirst().orElse(null);
    }
}
