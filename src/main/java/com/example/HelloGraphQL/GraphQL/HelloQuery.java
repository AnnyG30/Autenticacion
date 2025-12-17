package com.example.HelloGraphQL.GraphQL;


import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.security.core.Authentication;

@Controller
public class HelloQuery {

    @QueryMapping
    public String hello() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean isUser  = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_USER"));

        if (isAdmin) return "Hola admin";
        if (isUser)  return "Hola usuario";
        return "hola";
    }
}
