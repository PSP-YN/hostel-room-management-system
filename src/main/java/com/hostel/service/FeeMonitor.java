package com.hostel.service;

import com.hostel.model.Student;

/** Periodically reports the number of students with pending fees. */
public class FeeMonitor implements Runnable {
    private final HostelService service;

    public FeeMonitor(HostelService service) {
        this.service = service;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                // Wait one minute between checks; do not continuously use CPU time.
                Thread.sleep(60_000);

                long pendingCount = service.students().stream()
                    .filter(student -> "Pending".equals(student.getFee()))
                    .count();

                System.out.println("[Fee Monitor] Students with pending fees: " + pendingCount);
            } catch (InterruptedException error) {
                // Restore the interrupt flag and leave the loop during shutdown.
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("[Fee Monitor] Background task stopped.");
    }
}
