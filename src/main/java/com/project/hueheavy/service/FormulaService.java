package com.project.hueheavy.service;

import com.project.hueheavy.dto.FormulaRequest;
import com.project.hueheavy.dto.FormulaResponse;
import com.project.hueheavy.exception.DuplicateFormulaNameException;
import com.project.hueheavy.exception.FormulaNotFoundException;
import com.project.hueheavy.mapper.FormulaMapper;
import com.project.hueheavy.model.Formula;
import com.project.hueheavy.model.FormulaComponent;
import com.project.hueheavy.repository.FormulaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FormulaService {

    private final FormulaRepository repository;
    private final FormulaMapper mapper;

    public FormulaService(FormulaRepository repository, FormulaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<FormulaResponse> getAll(String artist) {
        List<Formula> formulas = (artist != null && !artist.isBlank())
                ? repository.findByArtistIgnoreCase(artist)
                : repository.findAll();
        return formulas.stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public FormulaResponse getByName(String name) {
        return repository.findByName(name)
                .map(mapper::toResponse)
                .orElseThrow(() -> new FormulaNotFoundException(name));
    }

    public FormulaResponse create(FormulaRequest request) {
        if (repository.existsByName(request.getName())) {
            throw new DuplicateFormulaNameException(request.getName());
        }
        Formula saved = repository.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    public FormulaResponse update(String name, FormulaRequest request) {
        Formula existing = repository.findByName(name)
                .orElseThrow(() -> new FormulaNotFoundException(name));

        // If the name is being changed, verify the new is not already taken
        if (!existing.getName().equals(request.getName()) && repository.existsByName(request.getName())) {
            throw new DuplicateFormulaNameException(request.getName());
        }

        existing.setName(request.getName());
        existing.setArtist(request.getArtist());
        existing.setFinish(request.getFinish());

        // Replace components in-place so orphanRemoval deletes the old rows
        existing.getComponents().clear();
        List<FormulaComponent> newComponents = request.getComponents().stream()
                .map(dto -> new FormulaComponent(dto.getPigmentName(), dto.getAmountMl(), existing))
                .toList();
        existing.getComponents().addAll(newComponents);

        return mapper.toResponse(repository.save(existing));
    }

    public void delete(String name) {
        Formula existing = repository.findByName(name)
                .orElseThrow(() -> new FormulaNotFoundException(name));
        repository.delete(existing);
    }

}
