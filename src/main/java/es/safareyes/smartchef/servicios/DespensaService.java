package es.safareyes.smartchef.servicios;

import es.safareyes.smartchef.dto.request.DespensaRequest;
import es.safareyes.smartchef.dto.response.DespensaResponse;

import java.util.List;
import java.util.Optional;

public interface DespensaService {

    List<DespensaResponse> listar(Long usuarioId);

    Optional<DespensaResponse> guardar(Long usuarioId, Long ingredienteId, DespensaRequest request);
}