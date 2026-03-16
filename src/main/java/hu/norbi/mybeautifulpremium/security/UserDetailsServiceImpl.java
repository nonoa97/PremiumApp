package hu.norbi.mybeautifulpremium.security;

import hu.norbi.mybeautifulpremium.model.employee.Employee;
import hu.norbi.mybeautifulpremium.repository.employee.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        try {
            int employeeCode = Integer.parseInt(username);
            Employee user = employeeRepository.findByEmployeeCode(employeeCode)
                    .orElseThrow(() -> new UsernameNotFoundException(username));
            return createUserDetails(user);
        } catch (NumberFormatException e) {
            throw new UsernameNotFoundException(username);
        }
    }

    public static UserDetails createUserDetails(Employee user) {
        return new UserInfo(
                user.getEmployeeCode().toString(),
                user.getPassword(),
                user.getAuthorities()
                        .stream()
                        .map(auth -> new SimpleGrantedAuthority(auth.name()))
                        .toList(),
                user.getStore().getStoreCode()
        );
    }




}
