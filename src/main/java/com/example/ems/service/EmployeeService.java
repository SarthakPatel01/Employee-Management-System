
package com.example.ems.service;
import com.example.ems.entity.Employee;
import com.example.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
 private final EmployeeRepository repo;
 public EmployeeService(EmployeeRepository repo){ this.repo=repo; }

 public List<Employee> getAll(){ return repo.findAll(); }
 public Employee create(Employee e){ return repo.save(e); }
 public Employee get(Long id){ return repo.findById(id).orElse(null); }
 public Employee update(Long id, Employee e){
   Employee emp=repo.findById(id).orElseThrow();
   emp.setName(e.getName());
   emp.setEmail(e.getEmail());
   emp.setDepartment(e.getDepartment());
   emp.setSalary(e.getSalary());
   return repo.save(emp);
 }
 public void delete(Long id){ repo.deleteById(id); }
}
