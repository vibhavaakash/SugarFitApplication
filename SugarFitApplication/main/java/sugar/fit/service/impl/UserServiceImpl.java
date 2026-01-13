package sugar.fit.service.impl;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import sugar.fit.dao.UserDao;
import sugar.fit.model.UserRequest;
import sugar.fit.model.UserResponse;
import sugar.fit.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    @Autowired
    @Lazy
    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public UserResponse save(UserRequest userRequest) {
        UserResponse userResponse = new UserResponse();
        userResponse.setUserId(userRequest.getUserId());
        return userResponse;
    }
}
