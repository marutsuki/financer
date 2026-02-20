package io.marutsuki.api.routes.aggregation;

import io.marutsuki.api.exceptions.MarutsukiException;
import io.marutsuki.api.middleware.constraints.FileExtensionConstraint;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

@Path("/api/aggregation")
public class AggregationResource {

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    public Response processCsv(@FileExtensionConstraint("csv") FileUpload file) throws FileNotFoundException {
        var fileName = file.fileName();
        try (InputStream is = new FileInputStream(file.uploadedFile().toFile())) {

        } catch (IOException e) {
            throw new MarutsukiException("CSV File could not be found", e);
        }
        return null;
    }
}
