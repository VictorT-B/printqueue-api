package com.vbitk.printqueue.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data // Gera Getters, Setters, toString, equals e hashCode automaticamente
@AllArgsConstructor // Gera um construtor com todos os argumentos
@NoArgsConstructor  // Gera um construtor vazio (obrigatório para frameworks)
public class PrintJob {

    @Id
    private UUID id;
    @NotBlank(message = "O nome do arquivo não pode estar vazio")
    private String fileName;
    @NotNull(message = "O tipo de filamento é obrigatório")
    private FilamentType filamentType;
    @NotNull(message = "O tempo estimado é de pelo menos 1 minuto")
    @Min(value = 1, message = "O tempo estimado deve ser pelo menos 1 minuto")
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