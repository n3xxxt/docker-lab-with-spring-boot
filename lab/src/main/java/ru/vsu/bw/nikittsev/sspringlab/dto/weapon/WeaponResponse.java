package ru.vsu.bw.nikittsev.sspringlab.dto.weapon;

public class WeaponResponse {
    private Integer weaponId;
    private Integer userId;
    private String weaponType;
    private String serialNumber;
    private Float caliber;
    private String status;
    private String notes;

    public WeaponResponse() {
    }

    public WeaponResponse(Integer weaponId, Integer userId, String weaponType,
                          String serialNumber, Float caliber, String status,
                          String notes) {
        this.weaponId = weaponId;
        this.userId = userId;
        this.weaponType = weaponType;
        this.serialNumber = serialNumber;
        this.caliber = caliber;
        this.status = status;
        this.notes = notes;
    }

    public Integer getWeaponId() {
        return weaponId;
    }

    public void setWeaponId(Integer weaponId) {
        this.weaponId = weaponId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getWeaponType() {
        return weaponType;
    }

    public void setWeaponType(String weaponType) {
        this.weaponType = weaponType;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Float getCaliber() {
        return caliber;
    }

    public void setCaliber(Float caliber) {
        this.caliber = caliber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}