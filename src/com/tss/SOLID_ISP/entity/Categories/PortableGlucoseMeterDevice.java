package com.tss.SOLID_ISP.entity.Categories;

import com.tss.SOLID_ISP.entity.Equipment;
import com.tss.SOLID_ISP.entity.operations.Loggable;

public class PortableGlucoseMeterDevice extends Equipment implements Loggable {
    public PortableGlucoseMeterDevice(String equipmentId, String name, String status) {
        super(equipmentId, name, status);
    }

    public void performMeasurement() {
        System.out.println(getEquipmentInfo() + " - Performing glucose measurement.");
        recordActivity("Performed glucose measurement");
        setStatus("Measurement Complete");
    }

    public void displayMeasurementResult() {
        System.out.println(getEquipmentInfo() + " - Displaying glucose measurement result.");
        recordActivity("Displayed measurement results");
    }

    @Override
    public void recordActivity(String activity) {
        System.out.println(getEquipmentInfo() + " - Log: " + activity);
    }
}
