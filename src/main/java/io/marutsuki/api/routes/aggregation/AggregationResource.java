package io.marutsuki.api.routes.aggregation;

import io.marutsuki.api.middleware.constraints.FileExtensionConstraint;
import io.marutsuki.config.Schema;
import io.marutsuki.services.transactions.csv.TransactionCsvProcessor;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import java.io.FileNotFoundException;

@Path("/api/aggregation")
public class AggregationResource {

    @Inject
    private TransactionCsvProcessor processor;
    @POST
    @Path("/{schema}")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    public Response processCsv(@PathParam("schema") Schema schema, @FileExtensionConstraint("csv") @RestForm("fileName") FileUpload file) throws FileNotFoundException {
        processor.process(schema, file.filePath());
        return null;
    }
}
