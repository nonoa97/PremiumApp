package hu.norbi.mybeautifulpremium;

import hu.norbi.mybeautifulpremium.model.employee.Authority;
import hu.norbi.mybeautifulpremium.model.employee.Employee;
import hu.norbi.mybeautifulpremium.repository.employee.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@RequiredArgsConstructor
public class MyBeautifulPremiumApplication implements CommandLineRunner {
	private final EmployeeRepository employeeRepository;
	private final PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(MyBeautifulPremiumApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if(!employeeRepository.existsByEmployeeCode(12345)){
			Employee employee = new Employee();
			employee.setFirstName("Admin");
			employee.setLastName("Admin");
			employee.setEmployeeCode(12345);
			employee.setPassword(passwordEncoder.encode("admin123"));
			employee.getAuthorities().add(Authority.ROLE_ADMIN);
			employee.getAuthorities().add(Authority.ROLE_STORE_ADMIN);
			employee.getAuthorities().add(Authority.ROLE_EMPLOYEE);
			employeeRepository.save(employee);
		}
	}
}
