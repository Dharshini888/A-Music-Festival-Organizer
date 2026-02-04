package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestService {

    @Autowired
    private GuestRepository guestRepository;

    public Guest createGuest(Guest guest) {
        return guestRepository.save(guest);
    }

    public Guest getGuestById(Long id) {
        return guestRepository.findById(id).orElse(null);
    }

    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }

    public Page<Guest> getAllGuests(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return guestRepository.findAll(pageable);
    }

    public void deleteGuest(Long id) {
        guestRepository.deleteById(id);
    }

    public List<Guest> findByName(String name) {
        return guestRepository.findByName(name);
    }
    public Guest updateGuest(Long id, Guest guestDetails) {

        return guestRepository.findById(id).map(guest -> {

            guest.setName(guestDetails.getName());

            guest.setEvent(guestDetails.getEvent());

            return guestRepository.save(guest);

        }).orElse(null);

    }
}
