package com.tss.SOLID_ISP.entity;

public abstract class Equipment {
    private final String equipmentId;
    private final String name;
    private String status;

    protected Equipment(String equipmentId, String name, String status) {
        if (equipmentId == null || equipmentId.isBlank()) {
            throw new IllegalArgumentException("Equipment ID must not be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Equipment name must not be empty");
        }
        this.equipmentId = equipmentId;
        this.name = name;
        this.status = status == null || status.isBlank() ? "Unknown" : status;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status != null && !status.isBlank()) {
            this.status = status;
        }
    }

    public String getEquipmentInfo() {
        return String.format("%s (%s) - Status: %s", name, equipmentId, status);
    }
}
