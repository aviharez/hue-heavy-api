package com.project.hueheavy.controller;

import com.project.hueheavy.dto.FormulaRequest;
import com.project.hueheavy.dto.FormulaResponse;
import com.project.hueheavy.service.FormulaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formulas")
@Tag(name = "Formula", description = "Pigment formula management endpoints")
public class FormulaController {

    private final FormulaService service;

    public FormulaController(FormulaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(
            summary = "List all formulas",
            description = "Returns all stored formulas. Optionally filter by artist name (case-insensitive).",
            responses = {
                    @ApiResponse(responseCode = "200", description = "List of formulas returned successfully")
            }
    )
    public ResponseEntity<List<FormulaResponse>> getAll(
            @Parameter(description = "Filter results by artist name (case-insensitive)")
            @RequestParam(required = false) String artist) {
        return ResponseEntity.ok(service.getAll(artist));
    }

    @GetMapping("/{name}")
    @Operation(
            summary = "Get a formula by name",
            description = "Retrieves a single formula using its exact name.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Formula found"),
                    @ApiResponse(responseCode = "404", description = "Formula not found",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
            }
    )
    public ResponseEntity<FormulaResponse> getByName(
            @Parameter(description = "Exact formula name") @PathVariable String name) {
        return ResponseEntity.ok(service.getByName(name));
    }

    @PostMapping
    @Operation(
            summary = "Create a new formula",
            description = "Saves a new pigment formula. The name must be unique.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Formula created successfully"),
                    @ApiResponse(responseCode = "409", description = "A formula with that name already exists",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
                    @ApiResponse(responseCode = "422", description = "Request body failed validation",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
            }
    )
    public ResponseEntity<FormulaResponse> create(@Valid @RequestBody FormulaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{name}")
    @Operation(
            summary = "Update a formula by name",
            description = "Replaces the full content of a formula identified by its current name. " +
                    "The name field in the request body can differ from the path variable to rename the formula.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Formula updated successfully"),
                    @ApiResponse(responseCode = "404", description = "Formula not found",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
                    @ApiResponse(responseCode = "409", description = "The new name conflicts with an existing formula",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
                    @ApiResponse(responseCode = "422", description = "Request body failed verification",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
            }
    )
    public ResponseEntity<FormulaResponse> update(
            @Parameter(description = "Current formula name") @PathVariable String name,
            @Valid @RequestBody FormulaRequest request) {
        return ResponseEntity.ok(service.update(name, request));
    }

    @DeleteMapping("/{name}")
    @Operation(
            summary = "Delete a formula by name",
            description = "Permanently removes a formula and all its components. ",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Formula deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "Formula not found",
                            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
            }
    )
    public ResponseEntity<Void> delete(
            @Parameter(description = "Exact formula name") @PathVariable String name) {
        service.delete(name);
        return ResponseEntity.noContent().build();
    }

}
