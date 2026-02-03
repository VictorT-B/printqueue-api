package com.vbitk.printqueue.repository;

import com.vbitk.printqueue.model.PrintJob;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

// Só de estender JpaRepository, o Spring cria: save(), findAll(), findById(), delete()...
public interface PrintJobRepository extends JpaRepository<PrintJob, UUID> {
}