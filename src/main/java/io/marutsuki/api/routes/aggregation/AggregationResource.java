package io.marutsuki.api.routes.aggregation;

import io.marutsuki.api.middleware.constraints.FileExtensionConstraint;
import io.marutsuki.services.transactions.csv.TransactionCsvProcessor;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import java.io.FileNotFoundException;

@Path("/api/aggregation")
public class AggregationResource {

    @Inject
    private TransactionCsvProcessor processor;
    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    public Response processCsv(@FileExtensionConstraint("csv") FileUpload file) throws FileNotFoundException {
        var fileName = file.fileName();

        return null;
    }
}
