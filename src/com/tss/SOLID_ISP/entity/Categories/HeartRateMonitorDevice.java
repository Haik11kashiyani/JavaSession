package com.tss.SOLID_ISP.entity.Categories;

import com.tss.SOLID_ISP.entity.Equipment;
import com.tss.SOLID_ISP.entity.operations.Loggable;
import com.tss.SOLID_ISP.entity.operations.Monitorable;
import com.tss.SOLID_ISP.entity.operations.Transmittable;

public class HeartRateMonitorDevice extends Equipment implements Monitorable, Transmittable, Loggable {
    public HeartRateMonitorDevice(String equipmentId, String name, String status) {
        super(equipmentId, name, status);
    }

    @Override
    public void startMonitoring() {
        System.out.println(getEquipmentInfo() + " - Heart rate monitoring started.");
        recordActivity("Started heart rate monitoring");
        setStatus("Monitoring");
    }

    @Override
    public void stopMonitoring() {
        System.out.println(getEquipmentInfo() + " - Heart rate monitoring stopped.");
        recordActivity("Stopped heart rate monitoring");
        setStatus("Idle");
    }

    @Override
    public void transmitData() {
        System.out.println(getEquipmentInfo() + " - Transmitting heart rate data to central server.");
        recordActivity("Transmitted monitoring data");
    }

    @Override
    public void recordActivity(String activity) {
        System.out.println(getEquipmentInfo() + " - Log: " + activity);
    }
}
