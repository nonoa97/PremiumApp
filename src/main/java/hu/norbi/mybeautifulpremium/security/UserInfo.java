package hu.norbi.mybeautifulpremium.security;

import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

@Getter
@Setter
public class UserInfo extends User {

    private String storeCode;

    public UserInfo(
            String username,
            String password,
            Collection<? extends GrantedAuthority> authorities,

            String  storeCode) {
        super(username, password, authorities);
        this.storeCode = storeCode;
    }



}
