package sugar.fit.service;

import sugar.fit.model.UserRequest;
import sugar.fit.model.UserResponse;

public interface UserService {
    UserResponse save(UserRequest userRequest);
}
