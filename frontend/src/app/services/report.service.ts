import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {AssigneeReport} from '../models/report.model';

@Injectable({
  providedIn: 'root'
})
export class ReportService {
  private apiUrl = 'http://localhost:8080/api/reports/assignees';

  constructor(private http: HttpClient) {
  }

  getAssigneeReport(): Observable<AssigneeReport[]> {
    return this.http.get<AssigneeReport[]>(this.apiUrl);
  }
}
