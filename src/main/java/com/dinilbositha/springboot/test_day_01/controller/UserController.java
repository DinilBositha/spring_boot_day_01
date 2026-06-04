package com.dinilbositha.springboot.test_day_01.controller;

import com.dinilbositha.springboot.test_day_01.model.UserModel;
import org.apache.catalina.User;
import org.springframework.http.converter.json.GsonBuilderUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@CrossOrigin
@RequestMapping(value = "api/v1/users")
public class UserController {

private List<UserModel> users = new ArrayList<>(List.of(
        new UserModel(1,"nimal"),
        new UserModel(2,"kasun")
));

@PostMapping
    public UserModel createUser(@RequestBody UserModel user) {
    user.setId(users.size() +1);
    user.setName("");
    users.add(user);
    return user;
}

@PutMapping("/{id}")
    public UserModel updateUser(@PathVariable Integer id,
                                @RequestBody UserModel updated) {
    for(UserModel u : users) {
        if(u.getId() == id){
            u.setName("chamara");
            return u;
        }
    }
    return null;
}

@DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id) {
    users.removeIf(u-> u.getId() == id);
    return "delete "+id+" users";
}

}
