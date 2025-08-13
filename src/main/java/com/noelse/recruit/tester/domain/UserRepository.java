package com.noelse.recruit.tester.domain;

import java.util.List;

public interface UserRepository
{
    List<User> getAll();

    void save(User nU);

    User getUser(String userName);
}
