package com.worldline.interview.mediator;

import java.util.ArrayList;
import java.util.List;

public interface ChatMediator {


    List<User> getUsers();
    void sendMessage(String message, User sender);
    void addUser(User user);
}
