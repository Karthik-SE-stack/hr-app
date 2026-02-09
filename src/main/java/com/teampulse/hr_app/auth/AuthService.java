package com.teampulse.hr_app.auth;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.teampulse.hr_app.security.JwtUtils;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    public Employee registerEmployee(Employee employee)
    {

        Optional<Employee> existingUser= employeeRepository.findByEmail(employee.getEmail());
        if(existingUser.isPresent())
        {
            throw new RuntimeException("Email already Present!!");
        }
        String hashedPassword = passwordEncoder.encode(employee.getPassword());
        employee.setPassword(hashedPassword);

        employee.setRole(Role.EMPLOYEE);
       
        return employeeRepository.save(employee);
        
    }

    public String Login(String email, String password)
    {
        Employee employee= employeeRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found"));

        if(!passwordEncoder.matches(password, employee.getPassword())){
            throw new RuntimeException("Invalid Password");
        }

        return jwtUtils.generateToken(employee.getEmail());

    }



}
