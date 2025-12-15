package ru.vsu.bw.nikittsev.sspringlab.dto.weapon;

public class CreateWeaponResponse {
    private Integer weaponId;

    public CreateWeaponResponse() {
    }

    public CreateWeaponResponse(Integer weaponId) {
        this.weaponId = weaponId;
    }

    public Integer getWeaponId() {
        return weaponId;
    }

    public void setWeaponId(Integer weaponId) {
        this.weaponId = weaponId;
    }
}