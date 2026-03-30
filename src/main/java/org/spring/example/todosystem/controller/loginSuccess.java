import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;

@GetMapping("/success")
public String loginSuccess(OAuth2AuthenticationToken authentication) {

    String email = authentication.getPrincipal().getAttribute("email");

    return "Login success: " + email;
}

void main() {
}
