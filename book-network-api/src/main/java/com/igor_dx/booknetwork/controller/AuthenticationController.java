package com.igor_dx.booknetwork.controller;

import com.igor_dx.booknetwork.exception.TokenNotFoundException;
import com.igor_dx.booknetwork.request.AuthenticationRequest;
import com.igor_dx.booknetwork.request.RegistrationRequest;
import com.igor_dx.booknetwork.response.AuthenticationResponse;
import com.igor_dx.booknetwork.service.AuthenticationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
@Tag(name = "Authentication")
public class AuthenticationController {
 private final AuthenticationService authenticationService;

 @PostMapping("/register")
 @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<?> register(@RequestBody @Valid RegistrationRequest request) throws MessagingException {
     authenticationService.register(request);
     return ResponseEntity.status(HttpStatus.CREATED).build();
 }
 @PostMapping("/authenticate")
 @ResponseStatus(HttpStatus.OK)
  public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody @Valid AuthenticationRequest request) throws MessagingException {
   return ResponseEntity.ok(authenticationService.authenticate(request));
 }
 @GetMapping("/activate-account")
 @ResponseStatus(HttpStatus.OK)
 public ResponseEntity<?> activateAccount(@RequestParam String token) throws MessagingException, TokenNotFoundException {
  authenticationService.activateAccount(token);
  return ResponseEntity.ok().build();
 }
}
