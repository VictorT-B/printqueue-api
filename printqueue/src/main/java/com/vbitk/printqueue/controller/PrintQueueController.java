package com.vbitk.printqueue.controller;

import com.vbitk.printqueue.model.PrintJob;
import com.vbitk.printqueue.service.PrintQueueService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/jobs")
public class PrintQueueController {

    private final PrintQueueService service;

    public PrintQueueController(PrintQueueService service) {
        this.service = service;
    }

    @PostMapping
    public PrintJob createjob(@Valid @RequestBody PrintJob JobData){
        PrintJob newJob = new PrintJob(
                JobData.getFileName(),
                JobData.getFilamentType(),
                JobData.getEstimatedTimeInMinutes()
        );
        return service.addJob(newJob);
    }
    @GetMapping
    public List<PrintJob> getAllJobs(){
        return service.getAllJobs();
    }

    @GetMapping("/queue")
        public List<PrintJob> getPendingQueue(){
            return service.getPendingJobs();
        }
    // PATCH /jobs/{id}/start -> Tenta iniciar a impressão
    @PatchMapping("/{id}/start")
    public PrintJob startJob(@PathVariable UUID id) {
        return service.startPrinting(id);
    }
}

