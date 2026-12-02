import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// Backend ke Employee model ke hisab se Interface
export interface Employee {
  id?: number;
  firstName: string;
  lastName: string;
  email: string;
  department: string;
  designation: string;
  salary: number;
}

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {
  // Aapke Spring Boot backend ka URL
  private baseUrl = 'http://localhost:8081/api/v1/employees';

  constructor(private http: HttpClient) { }

  // 1. Saare Employees ko fetch karne ke liye
  getAllEmployees(): Observable<Employee[]> {
    return this.http.get<Employee[]>(this.baseUrl);
  }

  // 2. Ek single Employee ka data id se nikalne ke liye
  getEmployeeById(id: number): Observable<Employee> {
    return this.http.get<Employee>(`${this.baseUrl}/${id}`);
  }

  // 3. Naya Employee add karne ke liye
  createEmployee(employee: Employee): Observable<Employee> {
    return this.http.post<Employee>(this.baseUrl, employee);
  }

  // 4. Employee ka data update karne ke liye
  updateEmployee(id: number, employee: Employee): Observable<Employee> {
    return this.http.put<Employee>(`${this.baseUrl}/${id}`, employee);
  }

  // 5. Employee ko delete karne ke liye
  deleteEmployee(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
