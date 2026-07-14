package com.infosys.ci.rest.core.deposits.resources.v1_0;

import com.infosys.fip.rest.common.FIPAbstractRestEndpoint;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

@Path("/V1.0/banks/{BANKID}/AddOutboundInstrEntryAndVerify")
public class AddOutboundInstrEntryAndVerify extends FIPAbstractRestEndpoint {
  @POST
  public Response AddOutboundInstrEntryAndVerify_V1_0(@Context UriInfo ui, @Context HttpHeaders httpHeader, String req) {
    return processRequest(ui, httpHeader, req, "AddOutboundInstrEntryAndVerify_V1.0", "V1.0");
  }
}