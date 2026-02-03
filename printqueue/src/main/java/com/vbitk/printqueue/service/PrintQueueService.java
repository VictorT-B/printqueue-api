package com.vbitk.printqueue.service;

import com.vbitk.printqueue.model.PrintJob;
import com.vbitk.printqueue.model.PrintStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service // Avisa ao Spring: "Eu cuido da regra de negócio, pode me injetar em outros lugares"
public class PrintQueueService {

    // Simulando um banco de dados em memória
    private final List<PrintJob> queue = new ArrayList<>();

    public PrintJob addJob(PrintJob job) {
        queue.add(job);
        return job;
    }

    public List<PrintJob> getAllJobs() {
        return queue;
    }

    // Filtra apenas os pendentes (Stream API do Java é muito usada aqui)
    public List<PrintJob> getPendingJobs() {
        return queue.stream()
                .filter(job -> job.getStatus() == PrintStatus.PENDENTE)
                .collect(Collectors.toList());
    }


    public PrintJob startPrinting(UUID id) {

        boolean isPrinterBusy = queue.stream()
                .anyMatch(job -> job.getStatus() == PrintStatus.IMPRIMINDO);

        if (isPrinterBusy) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A impressora já está em uso!");
        }


        PrintJob jobToStart = queue.stream()
                .filter(job -> job.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trabalho não encontrado"));

        jobToStart.setStatus(PrintStatus.IMPRIMINDO);
        return jobToStart;
    }
}