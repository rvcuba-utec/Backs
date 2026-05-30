package org.test.week06lab01.account.application;

import java.security.Principal;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.test.week06lab01.account.domain.AccountService;
import org.test.week06lab01.auth.dto.UserInfoDto;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/private")
    public ResponseEntity<UserInfoDto> getPrivateInfo() {
        Authentication auth =
            SecurityContextHolder.getContext().getAuthentication();
        UserDetails principal = (UserDetails) auth.getPrincipal();
        return ResponseEntity.ok(new UserInfoDto(principal.getUsername()));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public ResponseEntity<UserInfoDto> pedro() {
        Authentication auth =
            SecurityContextHolder.getContext().getAuthentication();
        UserDetails principal = (UserDetails) auth.getPrincipal();
        return ResponseEntity.ok(new UserInfoDto(principal.getUsername()));
    }
