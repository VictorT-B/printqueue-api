package com.vbitk.printqueue.service;

import com.vbitk.printqueue.model.PrintJob;
import com.vbitk.printqueue.model.PrintStatus;
import com.vbitk.printqueue.repository.PrintJobRepository; // Import novo
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PrintQueueService {

    private final PrintJobRepository repository; // Sai a List, entra o Repository

    public PrintQueueService(PrintJobRepository repository) {
        this.repository = repository;
    }

    public PrintJob addJob(PrintJob job) {
        return repository.save(job); // Salva no banco de verdade!
    }

    public List<PrintJob> getAllJobs() {
        return repository.findAll(); // SELECT * FROM print_job
    }

    public List<PrintJob> getPendingJobs() {
        // Busca tudo e filtra (poderia ser feito via SQL, mas assim funciona bem agora)
        return repository.findAll().stream()
                .filter(job -> job.getStatus() == PrintStatus.PENDENTE)
                .collect(Collectors.toList());
    }

    public PrintJob startPrinting(UUID id) {
        // Verifica no banco se alguém está imprimindo
        boolean isPrinterBusy = repository.findAll().stream()
                .anyMatch(job -> job.getStatus() == PrintStatus.IMPRIMINDO);

        if (isPrinterBusy) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A impressora já está em uso!");
        }

        // Busca pelo ID ou lança erro 404
        PrintJob jobToStart = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trabalho não encontrado"));

        jobToStart.setStatus(PrintStatus.IMPRIMINDO);
        return repository.save(jobToStart); // Atualiza o status no banco
    }
}