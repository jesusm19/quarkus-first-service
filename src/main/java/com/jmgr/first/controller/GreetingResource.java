package com.jmgr.first.controller;

import com.jmgr.first.model.GreetingResponse;
import com.jmgr.first.model.GreetingParametersResponse;
import com.jmgr.first.service.GreetingCsvService;
import com.jmgr.first.service.GreetingPdfService;
import jakarta.inject.Inject;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Request;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Variant;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.HashMap;
import java.util.List;

@Path("/hello")
@Tag(name = "Greeting", description = "Endpoints de saludo")
public class GreetingResource {
    private static final MediaType APPLICATION_PDF = MediaType.valueOf("application/pdf");
    private static final MediaType TEXT_CSV = MediaType.valueOf("text/csv; charset=UTF-8");
    private static final List<Variant> SUPPORTED_VARIANTS = Variant.VariantListBuilder.newInstance()
            .mediaTypes(MediaType.APPLICATION_JSON_TYPE, MediaType.APPLICATION_XML_TYPE, APPLICATION_PDF, TEXT_CSV)
            .add()
            .build();
    private final GreetingCsvService greetingCsvService;
    private final GreetingPdfService greetingPdfService;

    @Inject
    public GreetingResource(GreetingCsvService greetingCsvService, GreetingPdfService greetingPdfService) {
        this.greetingCsvService = greetingCsvService;
        this.greetingPdfService = greetingPdfService;
    }

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML, "application/pdf", "text/csv"})
    @Operation(
            summary = "Saludo",
            description = "Devuelve los datos de saludo como JSON, XML, PDF o CSV según el encabezado Accept")
    public Response hello(@Context Request request) {
        Variant selectedVariant = request.selectVariant(SUPPORTED_VARIANTS);
        if (selectedVariant == null) {
            return Response.notAcceptable(SUPPORTED_VARIANTS).build();
        }

        GreetingResponse greetingResponse = new GreetingResponse("Jesus", 37, "Hello from Quarkus REST");
        MediaType mediaType = selectedVariant.getMediaType();

        if (APPLICATION_PDF.isCompatible(mediaType)) {
            return Response.ok(greetingPdfService.createGreetingPdf(greetingResponse), mediaType)
                    .header("Content-Disposition", "attachment; filename=\"greeting.pdf\"")
                    .build();
        }
        if (TEXT_CSV.isCompatible(mediaType)) {
            return Response.ok(greetingCsvService.createGreetingCsv(greetingResponse), mediaType)
                    .header("Content-Disposition", "attachment; filename=\"greeting.csv\"")
                    .build();
        }
        return Response.ok(greetingResponse, mediaType).build();
    }

    @GET
    @Path("/{name}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
            summary = "Saludo por nombre",
            description = "Devuelve el nombre recibido como parámetro de ruta (de 4 a 10 caracteres) en un objeto JSON")
    public Response getNamePath(@Size(min = 4, max = 10) @PathParam("name") String name) {
        HashMap<String, String> response = new HashMap<>();
        response.put("name", name);
        return Response.ok(response, MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/parameters")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
            summary = "Parámetros de saludo",
            description = "Devuelve en JSON el valor del query param, la edad y el encabezado X-Custom-Header")
    @APIResponse(responseCode = "400", description = "Falta un parámetro obligatorio o age es negativo")
    public Response getParameters(
            @NotBlank @QueryParam("queryParam") String queryParam,
            @NotNull @Min(0) @QueryParam("age") Integer age,
            @NotBlank @HeaderParam("X-Custom-Header") String headerValue) {
        return Response.ok(new GreetingParametersResponse(queryParam, age, headerValue), MediaType.APPLICATION_JSON)
                .build();
    }
}
