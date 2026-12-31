package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("profile")
@CrossOrigin
public class ProfileController {

    private final ProfileService profileService;
    private final UserService userService;

    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    public int getById(Principal principal) {
        User user = userService.getByUserName(principal.getName());
        return user.getId();
    }

    @GetMapping("")
    @PreAuthorize("hasRole('ROLE_USER')")
    public Profile getProfile(Principal principal) {
        Profile profile = profileService.getById(getById(principal));
        if (profile == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return profile;
    }

    @PutMapping("")
    @PreAuthorize("hasRole('ROLE_USER')")
    public Profile updateProduct(@RequestBody Profile product, Principal principal) {
        if (profileService.getById(getById(principal)) == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return profileService.update(getById(principal), product);
    }

}
