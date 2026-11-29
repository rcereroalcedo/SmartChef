package es.safareyes.smartchef.mapper;

import es.safareyes.smartchef.modelos.RecetaIngrediente;

import java.util.List;

public record Coincidencia(
        int porcentaje,
        int disponibles,
        int total,
        List<RecetaIngrediente> faltan
) { }