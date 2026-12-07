package com.jmgr.first.controller;

import com.jmgr.first.model.User;
import com.jmgr.first.service.UserService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/users")
@Tag(name = "Users", description = "Operaciones de usuarios")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {
    private final UserService userService;

    @Inject
    public UserResource(UserService userService) {
        this.userService = userService;
    }

    @POST
    @Operation(
            summary = "Crear usuario",
            description = "Valida y devuelve el usuario recibido en JSON")
    @APIResponse(responseCode = "400", description = "El usuario contiene datos inválidos")
    public Response createUser(@Valid User user) {
        return Response.ok(userService.createUser(user), MediaType.APPLICATION_JSON).build();
    }
}
