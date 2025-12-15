package ru.vsu.bw.nikittsev.sspringlab.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.vsu.bw.nikittsev.sspringlab.dto.weapon.CreateWeaponRequest;
import ru.vsu.bw.nikittsev.sspringlab.dto.weapon.CreateWeaponResponse;
import ru.vsu.bw.nikittsev.sspringlab.dto.weapon.WeaponResponse;
import ru.vsu.bw.nikittsev.sspringlab.models.Weapon;
import ru.vsu.bw.nikittsev.sspringlab.services.WeaponService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@RestController
@Validated
public class WeaponController {

    private final WeaponService weaponService;

    public WeaponController(WeaponService weaponService) {
        this.weaponService = weaponService;
    }

    @PostMapping("users/{userId}/weapons")
    public ResponseEntity<CreateWeaponResponse> createWeapon(
            @RequestBody @Valid CreateWeaponRequest request,
            @PathVariable Integer userId) {
        CreateWeaponResponse response = weaponService.createWeapon(request, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("users/{userId}/weapons/{id}")
    public ResponseEntity<?> getWeaponById(@PathVariable Integer userId, @PathVariable Integer id) {
        WeaponResponse response = weaponService.getWeaponById(id, userId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("users/{userId}/weapons/search/{serial}")
    public ResponseEntity<List<Weapon>> getWeaponsBySerial(@PathVariable Integer userId, @PathVariable String serial) {
        List<Weapon> weapons = weaponService.searchBySerialNumber(userId, serial);

        return ResponseEntity.ok(weapons);
    }

    @PutMapping("users/{userId}/weapons/{id}")
    public ResponseEntity<WeaponResponse> updateWeapon(
            @PathVariable Integer id,
            @RequestBody CreateWeaponRequest request,
            @PathVariable Integer userId) {
        WeaponResponse response = weaponService.updateWeapon(id, request, userId);
         return ResponseEntity.ok(response);
    }

    @DeleteMapping("users/{userId}/weapons/{id}")
    public ResponseEntity<?> deleteWeapon(@PathVariable Integer userId, @PathVariable Integer id) {
        WeaponResponse response = weaponService.deleteWeapon(id, userId);

        return ResponseEntity.ok(response);
    }
}