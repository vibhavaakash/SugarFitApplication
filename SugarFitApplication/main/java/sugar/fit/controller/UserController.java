package sugar.fit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sugar.fit.model.ResponseModel;
import sugar.fit.model.UserRequest;
import sugar.fit.model.UserResponse;
import sugar.fit.service.UserService;
import sugar.fit.util.ResponseUtil;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping(value = "/save")
    public ResponseModel<UserResponse> saveUser(@RequestBody UserRequest userRequest){
        return ResponseUtil.execute(()->userService.save(userRequest),"Exception in save");
    }
}
