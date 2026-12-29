package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

import java.util.List;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }

    public Profile getById(int productId) {
        return profileRepository.findById(productId).orElse(null);
    }

    public List<Profile> profileList(){
        return profileRepository.findAll();
    }

    public Profile update(int productId, Profile product) {
        Profile existing = profileRepository.findById(productId).orElseThrow();
        existing.setAddress(product.getAddress());
        existing.setCity(product.getCity());
        existing.setEmail(product.getEmail());
        existing.setFirstName(product.getFirstName());
        existing.setLastName(product.getLastName());
        existing.setPhone(product.getPhone());
        existing.setState(product.getState());
        existing.setZip(product.getZip());
        return profileRepository.save(existing);
    }
}
