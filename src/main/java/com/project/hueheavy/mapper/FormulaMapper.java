package com.project.hueheavy.mapper;

import com.project.hueheavy.dto.FormulaComponentDto;
import com.project.hueheavy.dto.FormulaRequest;
import com.project.hueheavy.dto.FormulaResponse;
import com.project.hueheavy.model.Formula;
import com.project.hueheavy.model.FormulaComponent;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FormulaMapper {

    public Formula toEntity(FormulaRequest request) {
        Formula formula = new Formula();
        formula.setName(request.getName());
        formula.setArtist(request.getArtist());
        formula.setFinish(request.getFinish());

        List<FormulaComponent> components = request.getComponents().stream()
                .map(dto -> new FormulaComponent(dto.getPigmentName(), dto.getAmountMl(), formula))
                .toList();
        formula.setComponents(components);

        return formula;
    }

    public FormulaResponse toResponse(Formula formula) {
        List<FormulaComponentDto> componentDtos = formula.getComponents().stream()
                .map(c -> new FormulaComponentDto(c.getPigmentName(), c.getAmountMl()))
                .toList();

        return new FormulaResponse(
                formula.getId(),
                formula.getName(),
                formula.getArtist(),
                formula.getFinish(),
                componentDtos
        );
    }

}
