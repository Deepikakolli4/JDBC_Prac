package org.example;

import jakarta.ws.rs.*;

@Path("/aliens")
public class Resources {

    @GET
    @Path("/{id}")
    public String test(@PathParam("id") int id) {
        System.out.println("Inside Resource");
        return "ID = " + id;
    }
}