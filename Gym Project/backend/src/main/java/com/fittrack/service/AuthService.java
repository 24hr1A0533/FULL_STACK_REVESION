package com.fittrack.service;
import com.fittrack.entity.UserAccount; import com.fittrack.exception.BusinessException; import com.fittrack.repository.UserAccountRepository; import org.springframework.stereotype.Service; import java.util.Map;
@Service public class AuthService {
 private final UserAccountRepository r; public AuthService(UserAccountRepository r){this.r=r;}
 public Map<String,Object> login(String u,String p){UserAccount x=r.findByUsername(u).orElseThrow(()->new BusinessException("Invalid username or password"));if(!x.getPassword().equals(p))throw new BusinessException("Invalid username or password");return Map.of("username",x.getUsername(),"role",x.getRole());}
}
