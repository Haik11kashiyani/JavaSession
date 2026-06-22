package com.tss.SOLID_ISP.Controller;

import com.tss.SOLID_ISP.entity.Categories.HeartRateMonitorDevice;
import com.tss.SOLID_ISP.entity.Categories.LaboratoryAnalyzerDevice;
import com.tss.SOLID_ISP.entity.Categories.MRIMachineDevice;
import com.tss.SOLID_ISP.entity.Categories.PortableGlucoseMeterDevice;
import com.tss.SOLID_ISP.entity.Categories.VentilatorDevice;

import java.time.LocalDate;

public class EquipmentController {
    public static void runDemo() {
        HeartRateMonitorDevice heartRateMonitor = new HeartRateMonitorDevice("Hrm", "Heart Rate Monitor", "Ready");
        MRIMachineDevice mriMachine = new MRIMachineDevice("Mri", "MRI Machine", "Ready");
        VentilatorDevice ventilator = new VentilatorDevice("Vent", "Ventilator", "Ready");
        PortableGlucoseMeterDevice glucoseMeter = new PortableGlucoseMeterDevice("Pgm", "Portable Glucose Meter", "Ready");
        LaboratoryAnalyzerDevice analyzer = new LaboratoryAnalyzerDevice("Lab 1", "Laboratory Analyzer", "Ready");

        heartRateMonitor.startMonitoring();
        heartRateMonitor.transmitData();
        heartRateMonitor.stopMonitoring();

        mriMachine.performScan();
        mriMachine.generateReport();
        mriMachine.calibrate();

        ventilator.startMonitoring();
        ventilator.triggerEmergencyAlert();
        ventilator.performMaintenance(LocalDate.now());
        ventilator.stopMonitoring();

        glucoseMeter.performMeasurement();
        glucoseMeter.displayMeasurementResult();

        analyzer.analyzeSamples();
        analyzer.generateReport();
        analyzer.calibrate();
        analyzer.transmitData();
    }
}
