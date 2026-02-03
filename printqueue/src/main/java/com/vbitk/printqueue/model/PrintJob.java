package com.vbitk.printqueue.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

@Data // Gera Getters, Setters, toString, equals e hashCode automaticamente
@AllArgsConstructor // Gera um construtor com todos os argumentos
@NoArgsConstructor  // Gera um construtor vazio (obrigatório para frameworks)
public class PrintJob {

    private UUID id;
    private String fileName;
    private FilamentType filamentType;
    private Integer estimatedTimeInMinutes;
    private PrintStatus status;
    private LocalDateTime createdAt;

    // Construtor personalizado para quando criamos um NOVO trabalho
    public PrintJob(String fileName, FilamentType filamentType, Integer estimatedTimeInMinutes) {
        this.id = UUID.randomUUID(); // Gera um ID único mundialmente
        this.fileName = fileName;
        this.filamentType = filamentType;
        this.estimatedTimeInMinutes = estimatedTimeInMinutes;
        this.status = PrintStatus.PENDENTE; // Status padrão
        this.createdAt = LocalDateTime.now();
    }
}