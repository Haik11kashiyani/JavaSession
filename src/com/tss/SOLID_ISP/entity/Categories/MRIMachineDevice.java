package com.tss.SOLID_ISP.entity.Categories;

import com.tss.SOLID_ISP.entity.Equipment;
import com.tss.SOLID_ISP.entity.operations.Calibratable;
import com.tss.SOLID_ISP.entity.operations.Loggable;
import com.tss.SOLID_ISP.entity.operations.Reportable;

public class MRIMachineDevice extends Equipment implements Reportable, Calibratable, Loggable {
    public MRIMachineDevice(String equipmentId, String name, String status) {
        super(equipmentId, name, status);
    }

    public void performScan() {
        System.out.println(getEquipmentInfo() + " - Performing MRI scan.");
        recordActivity("Performed diagnostic scan");
        setStatus("Scanning");
    }

    @Override
    public void generateReport() {
        System.out.println(getEquipmentInfo() + " - Generating diagnostic report.");
        recordActivity("Generated diagnostic report");
        setStatus("Report Ready");
    }

    @Override
    public void calibrate() {
        System.out.println(getEquipmentInfo() + " - Performing periodic calibration.");
        recordActivity("Calibrated MRI machine");
        setStatus("Calibrated");
    }

    @Override
    public void recordActivity(String activity) {
        System.out.println(getEquipmentInfo() + " - Log: " + activity);
    }
}
