package com.tss.SOLID_ISP.entity.Categories;

import com.tss.SOLID_ISP.entity.Equipment;
import com.tss.SOLID_ISP.entity.operations.Calibratable;
import com.tss.SOLID_ISP.entity.operations.Loggable;
import com.tss.SOLID_ISP.entity.operations.Reportable;
import com.tss.SOLID_ISP.entity.operations.Transmittable;

public class LaboratoryAnalyzerDevice extends Equipment implements Reportable, Calibratable, Transmittable, Loggable {
    public LaboratoryAnalyzerDevice(String equipmentId, String name, String status) {
        super(equipmentId, name, status);
    }

    public void analyzeSamples() {
        System.out.println(getEquipmentInfo() + " - Analyzing medical samples.");
        recordActivity("Analyzed medical samples");
        setStatus("Analysis Complete");
    }

    @Override
    public void generateReport() {
        System.out.println(getEquipmentInfo() + " - Generating laboratory report.");
        recordActivity("Generated laboratory report");
        setStatus("Report Ready");
    }

    @Override
    public void calibrate() {
        System.out.println(getEquipmentInfo() + " - Performing periodic calibration.");
        recordActivity("Calibrated laboratory analyzer");
        setStatus("Calibrated");
    }

    @Override
    public void transmitData() {
        System.out.println(getEquipmentInfo() + " - Transmitting report to central server.");
        recordActivity("Transmitted reports to server");
    }

    @Override
    public void recordActivity(String activity) {
        System.out.println(getEquipmentInfo() + " - Log: " + activity);
    }
}
