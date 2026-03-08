import { Component, OnInit } from '@angular/core';
import { ReportService } from '../../services/report.service';
import { AssigneeReport } from '../../models/report.model';

@Component({
  selector: 'app-report',
  templateUrl: './report.component.html',
  styleUrls: ['./report.component.css']
})
export class ReportComponent implements OnInit {
  reports: AssigneeReport[] = [];

  constructor(private reportService: ReportService) { }

  ngOnInit(): void {
    this.loadReport();
  }

  loadReport(): void {
    this.reportService.getAssigneeReport().subscribe({
      next: (data) => this.reports = data,
      error: (err) => alert('Hiba történt a riport betöltésekor!')
    });
  }
}
