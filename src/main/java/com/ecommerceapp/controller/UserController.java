package com.ecommerceapp.controller;

import com.ecommerceapp.dto.UserRequest;
import com.ecommerceapp.dto.UserResponse;
import com.ecommerceapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    //Using requestMapping in class level as "/api/users" are repeating again and again

    //Will make use of UserService in UserController
    private final UserService userService;

    @GetMapping
    //This is requestMapping at method level
    //@RequestMapping(value = "/api/users", method = RequestMethod.GET) // This is also user instead of @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers(){
        //These are the 2 ways of doing same thing (with this you have a control over responseEntity)
        return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
        //return ResponseEntity.ok(userService.fetchAllUsers());
    }

    @GetMapping("/{id}") //It is used to get specific {id}
    public ResponseEntity<UserResponse> getUser(@PathVariable long id){

        return userService.fetchUser(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
        //User user = userService.fetchUser(id);
        // if(user == null){
        //     return ResponseEntity.notFound().build();
        // }
        // return ResponseEntity.ok(user);

    }


    @PostMapping
    public ResponseEntity<String> createUsers(@RequestBody UserRequest userRequest){
        userService.addUsers(userRequest);
        return new ResponseEntity<>("User added Successfully", HttpStatus.CREATED);
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> updateUsers(@PathVariable long id, @RequestBody UserRequest updatedUserRequest){

        boolean updated = userService.updaterUser(id, updatedUserRequest);
        if(updated){
            return ResponseEntity.ok("User updated successfully");
        }
        return ResponseEntity.notFound().build();
    }
}

