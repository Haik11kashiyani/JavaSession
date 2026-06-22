package com.tss.SOLID_ISP.entity.Categories;

import com.tss.SOLID_ISP.entity.Equipment;
import com.tss.SOLID_ISP.entity.operations.Alertable;
import com.tss.SOLID_ISP.entity.operations.Loggable;
import com.tss.SOLID_ISP.entity.operations.Maintainable;
import com.tss.SOLID_ISP.entity.operations.Monitorable;

import java.time.LocalDate;

public class VentilatorDevice extends Equipment implements Monitorable, Alertable, Maintainable, Loggable {
    public VentilatorDevice(String equipmentId, String name, String status) {
        super(equipmentId, name, status);
    }

    @Override
    public void startMonitoring() {
        System.out.println(getEquipmentInfo() + " - Starting ventilator support and monitoring.");
        recordActivity("Started ventilator monitoring");
        setStatus("Supporting");
    }

    @Override
    public void stopMonitoring() {
        System.out.println(getEquipmentInfo() + " - Stopping ventilator support.");
        recordActivity("Stopped ventilator monitoring");
        setStatus("Idle");
    }

    @Override
    public void triggerEmergencyAlert() {
        System.out.println(getEquipmentInfo() + " - Emergency alert triggered due to abnormal condition.");
        recordActivity("Triggered emergency alert");
        setStatus("Alert");
    }

    @Override
    public void performMaintenance(LocalDate date) {
        System.out.println(getEquipmentInfo() + " - Performing scheduled maintenance on " + date + ".");
        recordActivity("Performed maintenance on " + date);
        setStatus("Maintained");
    }

    @Override
    public void recordActivity(String activity) {
        System.out.println(getEquipmentInfo() + " - Log: " + activity);
    }
}
