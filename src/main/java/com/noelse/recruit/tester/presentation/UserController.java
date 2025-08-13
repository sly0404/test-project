package com.noelse.recruit.tester.presentation;

import ch.qos.logback.core.util.ExecutorServiceUtil;
import com.noelse.recruit.tester.application.UserService;
import com.noelse.recruit.tester.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * Controller for Users.
 */
@Controller("/users")
public class UserController
{

    private final UserService service;
    private ThreadPoolExecutor executor = ExecutorServiceUtil.newThreadPoolExecutor();

    /**
     * Constructor for User Service.
     *
     * @param userService
     */
    public UserController(UserService service)
    {
        this.service = service;
    }

    /**
     * Returns users.
     *
     * @return the list of users.
     */
    public Page<User> list()
    {
        List<User> users = service.listAll();
        Page<User> page = new PageImpl<>(users.stream().sorted(Comparator.comparing(User::getName))
                .limit(5).toList(), Pageable.ofSize(5), 5);
        return page;
    }


    /**
     * Creates a user
     *
     * @param name the name of the user
     * @param road the road they live on
     * @param postcode the post code they live at
     * @return
     */
    @PostMapping("/")
    public User create(String name, String road, String postcode, String country)
    {
        try
        {
            return service.insert(name, road, postcode, country);
        }
        catch (IllegalAccessException e) {
        }
        return null;
    }

    /**
     * Find a User by name.
     *
     * @param name the name to filter
     * @return the User. Can be null.
     */
    @PostMapping("/{name}")
    public User getByName(@RequestParam String name) throws ExecutionException, InterruptedException
    {

        return executor.submit(() -> service.listAll().stream()
                .filter(u ->name.equals(u.getName())).findFirst().get()).get();

    }
}
