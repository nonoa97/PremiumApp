package hu.norbi.mybeautifulpremium.security;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {

    public UserInfo getCurrentUser() {
        return (UserInfo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    public String getCurrentUserStoreCode() {
        return getCurrentUser().getStoreCode();
    }

    public Integer getCurrentUserEmployeeCode() {
        return Integer.parseInt(getCurrentUser().getUsername());
    }

    public boolean hasAuthority(String authority) {
        return getCurrentUser().getAuthorities().stream()
                .anyMatch(grantedAuthority -> authority.equals(grantedAuthority.getAuthority()));
    }
}
