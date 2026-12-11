package es.safareyes.smartchef.controladores;

import es.safareyes.smartchef.dto.request.BuscarPorIngredientesRequest;
import es.safareyes.smartchef.dto.response.RecetaPropuestaResponse;
import es.safareyes.smartchef.security.UsuarioDetails;
import es.safareyes.smartchef.servicios.PropuestaRecetaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/recetas")
@RequiredArgsConstructor
public class PropuestaRecetaController {

    private final PropuestaRecetaService propuestaRecetaService;

    @PostMapping("/buscar-por-ingredientes")
    public List<RecetaPropuestaResponse> buscarPorIngredientes(
            @Valid @RequestBody(required = false) BuscarPorIngredientesRequest request,
            @AuthenticationPrincipal UsuarioDetails quien) {

        BuscarPorIngredientesRequest peticion =
                request != null ? request : new BuscarPorIngredientesRequest(null, null);
        return propuestaRecetaService.buscarPorIngredientes(quien.usuario().getId(), peticion);
    }
}