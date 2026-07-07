package com.example.demo.service;

import com.example.demo.dto.ReportDTO;
import com.example.demo.entity.Report;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportService {

     private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public List<ReportDTO> getAllReports() {
        return reportRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ReportDTO> generateAnalyticsReport() {
        return reportRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ReportDTO> getReportByEventId(Long eventId) {
        return reportRepository.findByEvent_Id(eventId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ReportDTO createReport(Report report) {
        if (report.getGeneratedAt() == null) {
            report.setGeneratedAt(LocalDateTime.now());
        }
        if (report.getType() != null && report.getReportType() == null) {
            report.setReportType(report.getType());
        }
        return toDTO(reportRepository.save(report));
    }

    public ReportDTO updateReport(Long id, Report updated) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found with id: " + id));
        report.setName(updated.getName());
        report.setType(updated.getType());
        report.setReportType(updated.getReportType());
        report.setContent(updated.getContent());
        return toDTO(reportRepository.save(report));
    }

    public void deleteReport(Long id) {
        if (!reportRepository.existsById(id)) {
            throw new ResourceNotFoundException("Report not found with id: " + id);
        }
        reportRepository.deleteById(id);
    }

    private ReportDTO toDTO(Report report) {
        ReportDTO dto = new ReportDTO();
        dto.setId(report.getId());
        dto.setGeneratedAt(report.getGeneratedAt());
        dto.setReportType(report.getReportType());
        dto.setContent(report.getContent());
        dto.setName(report.getName());
        dto.setType(report.getType());
        if (report.getEvent() != null) dto.setEventId(report.getEvent().getId());
        return dto;
    }
}
