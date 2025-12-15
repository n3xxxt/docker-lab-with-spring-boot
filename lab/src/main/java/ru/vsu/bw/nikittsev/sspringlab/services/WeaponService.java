package ru.vsu.bw.nikittsev.sspringlab.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vsu.bw.nikittsev.sspringlab.dto.weapon.WeaponResponse;
import ru.vsu.bw.nikittsev.sspringlab.exceptions.NotFoundException;
import ru.vsu.bw.nikittsev.sspringlab.models.Weapon;
import ru.vsu.bw.nikittsev.sspringlab.repositories.WeaponRepository;
import ru.vsu.bw.nikittsev.sspringlab.dto.weapon.CreateWeaponResponse;
import ru.vsu.bw.nikittsev.sspringlab.dto.weapon.CreateWeaponRequest;

import java.sql.SQLException;
import java.util.List;


@Service
public class WeaponService {

    private final WeaponRepository weaponRepository;

    @Autowired
    public WeaponService(WeaponRepository weaponRepository) {
        this.weaponRepository = weaponRepository;
    }

    public void addWeapon(Weapon weapon) {
        weaponRepository.save(weapon);
    }

    public WeaponResponse getWeaponById(Integer weaponId, Integer userId) {
        Weapon existingWeapon = weaponRepository.findById(weaponId);

        if (existingWeapon == null) {
            throw new NotFoundException("Такой ствола не существует");
        }

        if (!existingWeapon.getUserId().equals(userId)) {
            throw new SecurityException("Weapon does not belong to user");
        }

        return getWeaponResponse(existingWeapon);
    }

    public List<Weapon> getUserWeapons(int userId) {
        return weaponRepository.findByUserId(userId);

    }

    public WeaponResponse updateWeapon(Integer weaponId, CreateWeaponRequest request, Integer userId) {
            Weapon existingWeapon = weaponRepository.findById(weaponId);

            if (existingWeapon == null) {
                throw new NotFoundException("Такой ствола не существует");
            }


            if (!existingWeapon.getUserId().equals(userId)) {
                throw new SecurityException("Weapon does not belong to user");
            }


            existingWeapon.setWeaponType(request.getWeaponType());
            existingWeapon.setSerialNumber(request.getSerialNumber());
            existingWeapon.setCaliber(request.getCaliber());
            existingWeapon.setStatus(request.getStatus());
            existingWeapon.setNotes(request.getNotes());


            weaponRepository.update(existingWeapon);


            return getWeaponResponse(existingWeapon);

    }

    public WeaponResponse deleteWeapon(Integer weaponId, Integer userId) {

            Weapon existingWeapon = weaponRepository.findById(weaponId);

            if (existingWeapon == null) {
                throw new NotFoundException("Такой ствола не существует");
            }

            if (!existingWeapon.getUserId().equals(userId)) {
                throw new SecurityException("Weapon does not belong to user");
            }

            weaponRepository.delete(weaponId);

            return getWeaponResponse(existingWeapon);


    }

    public List<Weapon> searchBySerialNumber(int id, String searchTerm) {
        return weaponRepository.findBySerialAndUser(searchTerm, id);
    }

    public CreateWeaponResponse createWeapon(CreateWeaponRequest request, Integer userId) {
        Weapon weapon = new Weapon(
                    userId,
                    request.getWeaponType(),
                    request.getSerialNumber(),
                    request.getCaliber(),
                    request.getStatus(),
                    request.getNotes()
            );

            weaponRepository.save(weapon);

            return new CreateWeaponResponse(weapon.getWeaponId());
    }

    private static WeaponResponse getWeaponResponse(Weapon existingWeapon) {
        return new WeaponResponse(
                existingWeapon.getWeaponId(),
                existingWeapon.getUserId(),
                existingWeapon.getWeaponType(),
                existingWeapon.getSerialNumber(),
                existingWeapon.getCaliber(),
                existingWeapon.getStatus(),
                existingWeapon.getNotes()
        );
    }
}