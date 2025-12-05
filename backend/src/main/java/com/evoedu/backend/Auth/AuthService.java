package com.evoedu.backend.Auth;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.evoedu.backend.Jwt.JwtService;
import com.evoedu.backend.User.Role;
import com.evoedu.backend.User.User;
import com.evoedu.backend.User.UserRepository;
import com.evoedu.backend.services.EmailService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final EmailService emailService;
    
    public AuthResponse login(LoginRequest request) {
        User user=userRepository.findByEmail(request.getEmail()).orElseThrow();    
        if (!user.getEnabled()){
            throw new RuntimeException("Cuenta no verificada. Porfavor verifica tu cuenta");
        }
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        String token = jwtService.getToken(user);
        return AuthResponse.builder()
        .token(token)
        .role(jwtService.getRoleFromToken(token))
        .expire(1234567890l)
        .build();
    }

    public User register(RegisterRequest request) {
        Optional<User> oUser = userRepository.findByEmail(request.getEmail());
        if (oUser.isPresent()){
            throw new RuntimeException("Este usuario ya existe");
        }
        Role role = getRoleFromUser(request);
        User user = User.builder()
        .institucion(request.getInstitucion() != null ? request.getInstitucion().toEntity() : null)
        .cargo(request.getCargo() != null ? request.getCargo().toEntity() : null)
        .username(request.getUsername())
        .email(request.getEmail())
        .password(passwordEncoder.encode(request.getPassword()))
        .verificationCode(generateVerficationCode())
        .verificationExpiration(LocalDateTime.now().plusMinutes(15))
        .enabled(false)
        .role(role)
        .build();

        sendVerificationEmail(user);

        return userRepository.save(user);
    }

    private Role getRoleFromUser(RegisterRequest request) {
        Set<String> managerRoles = Set.of("Sostenedor", "Directivo");
        if(request.getCargo() == null){
            return Role.ADMIN;
        }
        if (managerRoles.contains(request.getCargo().getNombre())) {
            return Role.MANAGER;
        } 
        return Role.USER;
    }

    public void verifyUser(VerifyUser request){
        Optional<User> oUser = userRepository.findByEmail(request.getEmail());
        if (oUser.isPresent()){
            User user = oUser.get();
            if (user.getVerificationExpiration().isBefore(LocalDateTime.now())){
                throw new RuntimeException("Codigo de verificacion expirado!!");
            }
            if(user.getVerificationCode().equals(request.getVerificationCode())){
                user.setEnabled(true);
                user.setVerificationCode(null);
                user.setVerificationExpiration(null);
                userRepository.save(user);
            }else{
                throw new RuntimeException("Codigo de verificacion invalido");
            }
        }else{
            throw new RuntimeException("Uuario no encontrado");
        }
    }

    public void resendVerificationCode(String email){
        Optional<User> oUser = userRepository.findByEmail(email);
        if (oUser.isPresent()){
            User user = oUser.get();
            if (user.getEnabled()== true){
                throw new RuntimeException("Cuenta ya verificada");
            }
            user.setVerificationCode(generateVerficationCode());
            user.setVerificationExpiration(LocalDateTime.now().plusHours(1));
            sendVerificationEmail(user);
            userRepository.save(user);
        }else{
            throw new RuntimeException("Uuario no encontrado");
        }
    }

    public void sendVerificationEmail(User user){
        String subject = "Account Verification";
        String verificationCode = "VERIFICATION CODE " + user.getVerificationCode();
        String htmlMessage = "<html>"
                + "<body style=\"font-family: Arial, sans-serif;\">"
                + "<div style=\"background-color: #f5f5f5; padding: 20px;\">"
                + "<h2 style=\"color: #333;\">Welcome to our app!</h2>"
                + "<p style=\"font-size: 16px;\">Please enter the verification code below to continue:</p>"
                + "<div style=\"background-color: #fff; padding: 20px; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1);\">"
                + "<h3 style=\"color: #333;\">Verification Code:</h3>"
                + "<p style=\"font-size: 18px; font-weight: bold; color: #007bff;\">" + verificationCode + "</p>"
                + "</div>"
                + "</div>"
                + "</body>"
                + "</html>";
        try {
            emailService.sendVerificationEmail(user.getEmail(), subject, htmlMessage);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
    public String generateVerficationCode(){
        Random random = new Random();
        int code = random.nextInt(900000) + 100000;
        return String.valueOf(code);
    }

}
