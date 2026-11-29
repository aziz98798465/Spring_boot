package tn.esprit.autoloc.web.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.Client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ClientMapperTest {

    private final ClientMapper mapper = new ClientMapperImpl();

    @Test
    void doitMapperUneCreationSansEmailNiTelephone() {
        ClientRequestDto request = new ClientRequestDto(
                "Ben Ali", "Amine", null, null);

        Client client = mapper.toEntity(request);

        assertEquals("Ben Ali", client.getNom());
        assertEquals("Amine", client.getPrenom());
        assertNull(client.getEmail());
        assertNull(client.getTelephone());
        assertEquals(java.time.LocalDate.now(), client.getDateInscription());
    }

    @Test
    void doitMapperUneReponseSansEmailEtSansInformationsPermis() {
        Client client = new Client();
        client.setIdClient(7L);
        client.setNom("Ben Ali");
        client.setPrenom("Amine");
        client.setTelephone("22123456");

        ClientResponseDto response = mapper.toResponseDto(client);

        assertEquals(7L, response.getIdClient());
        assertEquals("Ben Ali", response.getNom());
        assertEquals("Amine", response.getPrenom());
        assertEquals("22123456", response.getTelephone());
    }
}
