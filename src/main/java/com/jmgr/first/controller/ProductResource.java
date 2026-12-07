package com.jmgr.first.controller;

import com.jmgr.first.model.Product;
import com.jmgr.first.service.ProductService;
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

@Path("/products")
@Tag(name = "Products", description = "Operaciones de productos")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ProductResource {
    private final ProductService productService;

    @Inject
    public ProductResource(ProductService productService) {
        this.productService = productService;
    }

    @POST
    @Operation(
            summary = "Crear producto",
            description = "Valida y devuelve el producto recibido en JSON")
    @APIResponse(responseCode = "400", description = "El producto contiene datos inválidos")
    public Response createProduct(@Valid Product product) {
        return Response.ok(productService.createProduct(product), MediaType.APPLICATION_JSON).build();
    }
}
