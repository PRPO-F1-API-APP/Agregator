package com.F1.app.agregator.api;

import com.F1.app.agregator.services.DirkaNeObstajaIzjema;
import com.F1.app.agregator.services.RezultatNiNaVoljoIzjema;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import java.util.stream.Collectors;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import si.unilj.fri.prpo.agregator.api.model.Problem;

/** Izjeme pretvori v odgovore po RFC 9457. */
public class NapakeMapper {

    private static final String PROBLEM_JSON = "application/problem+json";

    @ServerExceptionMapper
    public Response dirkaNeObstaja(DirkaNeObstajaIzjema izjema, UriInfo uri) {
        return problem(404, "/problemi/dirka-ne-obstaja", "Dirka ne obstaja", izjema.getMessage(), uri);
    }

    @ServerExceptionMapper
    public Response rezultatNiNaVoljo(RezultatNiNaVoljoIzjema izjema, UriInfo uri) {
        return problem(404, "/problemi/rezultat-ni-na-voljo", "Rezultat ni na voljo", izjema.getMessage(), uri);
    }

    /** Parameter manjka ali krši omejitev iz pogodbe, npr. limit=101. */
    @ServerExceptionMapper
    public Response neveljavenVnos(ConstraintViolationException izjema, UriInfo uri) {
        String razlogi = izjema.getConstraintViolations().stream()
                .map(krsitev -> "Parameter " + imeParametra(krsitev) + " " + krsitev.getMessage() + ".")
                .sorted()
                .collect(Collectors.joining(" "));
        return neveljavenVnos(razlogi, uri);
    }

    /**
     * Quarkus sproži NotFoundException za neznano pot, pa tudi takrat, ko parametra
     * ne more pretvoriti v število, npr. sezona=abc. Drugi primer je po pogodbi 422.
     */
    @ServerExceptionMapper
    public Response niNajdeno(NotFoundException izjema, UriInfo uri) {
        if (izjema.getCause() instanceof NumberFormatException) {
            return neveljavenVnos("Vrednost parametra ni veljavno celo število.", uri);
        }
        return problem(404, "about:blank", "Not Found", "Ta pot ne obstaja.", uri);
    }

    private static Response neveljavenVnos(String razlog, UriInfo uri) {
        return problem(422, "/problemi/neveljaven-vnos", "Neveljaven vnos", razlog, uri);
    }

    private static Response problem(int status, String type, String title, String detail, UriInfo uri) {
        Problem problem = new Problem()
                .type(type)
                .title(title)
                .status(status)
                .detail(detail)
                .instance(uri.getRequestUri().getRawPath());
        return Response.status(status).type(PROBLEM_JSON).entity(problem).build();
    }

    /** Pot kršitve je npr. vrniDirke.limit; ime parametra je zadnji del. */
    private static String imeParametra(ConstraintViolation<?> krsitev) {
        String ime = "";
        for (Path.Node del : krsitev.getPropertyPath()) {
            ime = del.getName();
        }
        return ime;
    }
}
