package io.marutsuki.api.routes.aggregation;

import io.marutsuki.api.middleware.constraints.FileExtensionConstraint;
import io.marutsuki.config.Schema;
import io.marutsuki.services.transactions.csv.TransactionCsvProcessor;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

@Path("/api/aggregation")
public final class AggregationResource {

    private final TransactionCsvProcessor processor;

    public AggregationResource(TransactionCsvProcessor processor) {
        this.processor = processor;
    }

    @POST
    @Path("/{schema}")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    public String processCsv(@PathParam("schema") Schema schema,
                           @FileExtensionConstraint("csv") @RestForm("fileName") FileUpload file) {
        processor.process(schema, file.filePath());
        return null;
    }
}
