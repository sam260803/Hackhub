package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.state.Concluso;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Invia Pagamento".
 */
@Service
@Transactional
public class GestoreInviaPagamento {
    private final HackathonRepository hackathonRepository;
    private final SistemaDiPagamento sistemaDiPagamento;

    public GestoreInviaPagamento(HackathonRepository hackathonRepository,
                                 SistemaDiPagamento sistemaDiPagamento) {
        this.hackathonRepository = hackathonRepository;
        this.sistemaDiPagamento = sistemaDiPagamento;
    }

    /**
     * Eroga il premio al team vincitore e archivia l'hackathon.
     */
    public void inviaPagamento(int idHackathon, int idOrganizzatore) {
        Hackathon hackathon = hackathonRepository.getHackathon(idHackathon);
        if (hackathon == null) {
            throw new IllegalArgumentException("Hackathon inesistente");
        }
        if (!(hackathon.getStato() instanceof Concluso)) {
            throw new IllegalStateException("L'hackathon non è in stato Concluso");
        }
        if (hackathon.getTeamVincitore() == null) {
            throw new IllegalStateException("Team vincitore non proclamato");
        }
        if (hackathon.getOrganizzatore() == null
                || hackathon.getOrganizzatore().getId() != idOrganizzatore) {
            throw new IllegalStateException("Hackathon non organizzato dall'organizzatore");
        }

        boolean esito = sistemaDiPagamento.eroga(
                hackathon.getPremio(), hackathon.getTeamVincitore());
        if (!esito) {
            throw new IllegalStateException("Pagamento non riuscito");
        }

        hackathon.archivia();
        hackathonRepository.salva(hackathon);
    }
}
