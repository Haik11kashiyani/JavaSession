package com.tss.SOLID_ISP.entity.operations;

import java.time.LocalDate;

public interface Maintainable {
    void performMaintenance(LocalDate date);
}
