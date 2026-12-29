package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.service.ProfileService;

@RestController
@RequestMapping("profile")
@CrossOrigin
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("")
    @PreAuthorize("hasRole('ROLE_USER')")
    public Profile getById() {
        Profile product = profileService.getById(1);

        if (product == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        return product;
    }

    @PutMapping("")
    @PreAuthorize("hasRole('ROLE_USER')")
    public Profile updateProduct( @RequestBody Profile product) {
        if (profileService.getById(1) == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return profileService.update(1, product);
    }

}
