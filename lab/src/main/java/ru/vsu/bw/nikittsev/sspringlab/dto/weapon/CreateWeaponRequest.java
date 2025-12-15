package ru.vsu.bw.nikittsev.sspringlab.dto.weapon;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateWeaponRequest {
    @NotBlank(message = "Тип оружия не может быть пустым")
    private String weaponType;

    @NotBlank(message = "Серийный номер не может быть пустым")
    private String serialNumber;

    @NotNull(message = "Калибр не может быть null")
    @Positive(message = "Калибр должен быть положительным числом")
    private Float caliber;

    private String status;
    private String notes;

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