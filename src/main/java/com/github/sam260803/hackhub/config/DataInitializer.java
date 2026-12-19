package com.github.sam260803.hackhub.config;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.RuoloStaff;
import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.entity.Utente;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.MembroStaffRepository;
import com.github.sam260803.hackhub.repository.SottomissioneRepository;
import com.github.sam260803.hackhub.repository.TeamRepository;
import com.github.sam260803.hackhub.repository.UtenteRepository;
import com.github.sam260803.hackhub.state.Concluso;
import com.github.sam260803.hackhub.state.InCorso;
import com.github.sam260803.hackhub.state.InIscrizione;
import com.github.sam260803.hackhub.state.InValutazione;
import com.github.sam260803.hackhub.state.Inviata;
import com.github.sam260803.hackhub.state.StatoHackathon;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final MembroStaffRepository membroStaffRepository;
    private final UtenteRepository utenteRepository;
    private final TeamRepository teamRepository;
    private final HackathonRepository hackathonRepository;
    private final SottomissioneRepository sottomissioneRepository;

    public DataInitializer(MembroStaffRepository membroStaffRepository,
                           UtenteRepository utenteRepository,
                           TeamRepository teamRepository,
                           HackathonRepository hackathonRepository,
                           SottomissioneRepository sottomissioneRepository) {
        this.membroStaffRepository = membroStaffRepository;
        this.utenteRepository = utenteRepository;
        this.teamRepository = teamRepository;
        this.hackathonRepository = hackathonRepository;
        this.sottomissioneRepository = sottomissioneRepository;
    }

    @Override
    public void run(String... args) {
        if (hackathonRepository.count() > 0) {
            return;
        }

        LocalDateTime now = LocalDateTime.now();

        MembroStaff organizzatore = staff("Organizzatore", "Demo",
                "organizzatore@hackhub.it", RuoloStaff.ORGANIZZATORE, now);
        MembroStaff giudice = staff("Giudice", "Demo",
                "giudice@hackhub.it", RuoloStaff.GIUDICE, now);
        MembroStaff mentore = staff("Mentore", "Demo",
                "mentore@hackhub.it", RuoloStaff.MENTORE, now);

        // Staff aggiuntivi per test automatici (non assegnati agli hackathon demo)
        staff("Giudice", "Due", "giudice2@hackhub.it", RuoloStaff.GIUDICE, now);
        staff("Mentore", "Due", "mentore2@hackhub.it", RuoloStaff.MENTORE, now);
        staff("Mentore", "Tre", "mentore3@hackhub.it", RuoloStaff.MENTORE, now);
        staff("Organizzatore", "Due", "organizzatore2@hackhub.it",
                RuoloStaff.ORGANIZZATORE, now);

        Utente mario = utente("Mario", "Rossi", "mario@hackhub.it", now);
        Utente luigi = utente("Luigi", "Bianchi", "luigi@hackhub.it", now);
        Utente anna = utente("Anna", "Verdi", "anna@hackhub.it", now);
        Utente paolo = utente("Paolo", "Neri", "paolo@hackhub.it", now);
        utente("Giulia", "Gialli", "giulia@hackhub.it", now);
        utente("Marco", "Blu", "marco@hackhub.it", now);

        Team alpha = new Team();
        alpha.setNome("Alpha");
        alpha.setDataCreazione(now);
        alpha.setCreatore(mario);
        alpha = teamRepository.save(alpha);

        Team beta = new Team();
        beta.setNome("Beta");
        beta.setDataCreazione(now);
        beta.setCreatore(anna);
        beta = teamRepository.save(beta);

        mario.setTeam(alpha);
        utenteRepository.save(mario);
        luigi.setTeam(alpha);
        utenteRepository.save(luigi);
        anna.setTeam(beta);
        utenteRepository.save(anna);
        paolo.setTeam(beta);
        utenteRepository.save(paolo);

        hackathon("Hackathon In Iscrizione", new InIscrizione(),
                now.plusDays(5), now.plusDays(7), now.plusDays(10), 1000,
                organizzatore, giudice, mentore);
        Hackathon inCorso = hackathon("Hackathon In Corso", new InCorso(),
                now.minusDays(1), now.minusDays(1), now.plusDays(5), 1500,
                organizzatore, giudice, mentore);
        Hackathon inValutazione = hackathon("Hackathon In Valutazione", new InValutazione(),
                now.minusDays(6), now.minusDays(5), now.minusDays(1), 1200,
                organizzatore, giudice, mentore);
        Hackathon concluso = hackathon("Hackathon Concluso", new Concluso(),
                now.minusDays(10), now.minusDays(9), now.minusDays(2), 1000,
                organizzatore, giudice, mentore);

        alpha.addHackathon(inCorso);
        alpha.addHackathon(inValutazione);
        alpha = teamRepository.save(alpha);

        concluso.setTeamVincitore(alpha);
        hackathonRepository.save(concluso);

        Sottomissione sottomissione = new Sottomissione();
        sottomissione.setMateriale("progetto.zip");
        sottomissione.setDataCaricamento(now.minusDays(2));
        sottomissione.setDataInvio(now.minusDays(1));
        sottomissione.setStato(new Inviata());
        sottomissione.setTeam(alpha);
        sottomissione.setHackathon(inValutazione);
        sottomissione.setAutore(mario);
        sottomissioneRepository.save(sottomissione);
    }

    private MembroStaff staff(String nome, String cognome, String email,
                              RuoloStaff ruolo, LocalDateTime now) {
        MembroStaff staff = new MembroStaff();
        staff.setNome(nome);
        staff.setCognome(cognome);
        staff.setEmail(email);
        staff.setPassword("password");
        staff.setDataRegistrazione(now);
        staff.setRuolo(ruolo);
        return membroStaffRepository.save(staff);
    }

    private Utente utente(String nome, String cognome, String email, LocalDateTime now) {
        Utente utente = new Utente();
        utente.setNome(nome);
        utente.setCognome(cognome);
        utente.setEmail(email);
        utente.setPassword("password");
        utente.setDataRegistrazione(now);
        return utenteRepository.save(utente);
    }

    private Hackathon hackathon(String nome, StatoHackathon stato,
                                LocalDateTime scadenza, LocalDateTime inizio,
                                LocalDateTime fine, double premio,
                                MembroStaff organizzatore, MembroStaff giudice,
                                MembroStaff mentore) {
        Hackathon hackathon = new Hackathon();
        hackathon.setNome(nome);
        hackathon.setRegolamento("Regolamento " + nome);
        hackathon.setLuogo("Camerino");
        hackathon.setScadenzaIscrizioni(scadenza);
        hackathon.setDataInizio(inizio);
        hackathon.setDataFine(fine);
        hackathon.setPremio(premio);
        hackathon.setNumMaxTeam(4);
        hackathon.setStato(stato);
        hackathon.setOrganizzatore(organizzatore);
        hackathon.setGiudice(giudice);
        hackathon.setMentori(new ArrayList<>(List.of(mentore)));
        return hackathonRepository.save(hackathon);
    }
}
