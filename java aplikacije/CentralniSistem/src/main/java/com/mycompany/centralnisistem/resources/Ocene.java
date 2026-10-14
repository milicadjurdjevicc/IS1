/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.centralnisistem.resources;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Resource;
import javax.jms.ConnectionFactory;
import javax.jms.JMSConsumer;
import javax.jms.JMSContext;
import javax.jms.JMSException;
import javax.jms.JMSProducer;
import javax.jms.Message;
import javax.jms.Queue;
import javax.jms.TextMessage;
import javax.ws.rs.DELETE;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 *
 * @author milic
 */

@Path("ocena")
@Produces(MediaType.APPLICATION_JSON)
public class Ocene {
    
    @Resource(lookup = "projekatConnFactory")
    ConnectionFactory connFactory;
    
    @Resource(lookup = "zahtevQueue")
    Queue queue;
    
    @Resource(lookup = "rezultatQueue")
    Queue rezultat;
    
    @Path("{id}")
    @GET
    public String dohvatiOcene(@PathParam ("id") int idA){
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 3);
            msg.setStringProperty("zahtev", "ocenaGET");
            msg.setIntProperty("id", idA);
            
            String correlationID = java.util.UUID.randomUUID().toString();
            msg.setJMSCorrelationID(correlationID);
           
            producer.send(queue, msg);
            
            JMSConsumer consumer = context.createConsumer(rezultat, "JMSCorrelationID = '" + correlationID + "'");

            TextMessage result = (TextMessage)consumer.receive();

            return result.getText();
            
            
        } catch (JMSException ex) {
            Logger.getLogger(Mesta.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return "EXCEPTION";
    }
    
    @Path("promena")
    @PUT
    public String promeniOcenu(@FormParam("idAudioSnimka") int idA, @FormParam("idKorisnika") int idK, @FormParam("ocena") int ocena){
        
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 3);
            msg.setStringProperty("zahtev", "ocenaPUT");
            msg.setIntProperty("idA", idA);
            msg.setIntProperty("idK", idK);
            msg.setIntProperty("ocena", ocena);
            
            String correlationID = java.util.UUID.randomUUID().toString();
            msg.setJMSCorrelationID(correlationID);
           
            producer.send(queue, msg);
            
            JMSConsumer consumer = context.createConsumer(rezultat, "JMSCorrelationID = '" + correlationID + "'");

            TextMessage result = (TextMessage)consumer.receive();

            return result.getText();
            
            
        } catch (JMSException ex) {
            Logger.getLogger(Mesta.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return "EXCEPTION";
    
    } 
    
    @POST
    public String postaviOcenu(@FormParam("idAudioSnimka") int idA, @FormParam("idKorisnika") int idK, @FormParam("ocena") int ocena, @FormParam("datumVreme") String datumVreme){
        
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 3);
            msg.setStringProperty("zahtev", "ocenaPOST");
            msg.setIntProperty("idA", idA);
            msg.setIntProperty("idK", idK);
            msg.setIntProperty("ocena", ocena);
            msg.setStringProperty("datumVreme", datumVreme);
            
            String correlationID = java.util.UUID.randomUUID().toString();
            msg.setJMSCorrelationID(correlationID);
           
            producer.send(queue, msg);
            
            JMSConsumer consumer = context.createConsumer(rezultat, "JMSCorrelationID = '" + correlationID + "'");

            TextMessage result = (TextMessage)consumer.receive();

            return result.getText();
            
            
        } catch (JMSException ex) {
            Logger.getLogger(Mesta.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return "EXCEPTION";
    
    } 
    
    @Path("{idK}/{idA}")
    @DELETE
    public String obrisiOcenu(@PathParam ("idK") int idK, @PathParam("idA") int idA){
        
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 3);
            msg.setStringProperty("zahtev", "ocenaDELETE");
            msg.setIntProperty("idA", idA);
            msg.setIntProperty("idK", idK);
            
            String correlationID = java.util.UUID.randomUUID().toString();
            msg.setJMSCorrelationID(correlationID);
           
            producer.send(queue, msg);
            
            JMSConsumer consumer = context.createConsumer(rezultat, "JMSCorrelationID = '" + correlationID + "'");

            TextMessage result = (TextMessage)consumer.receive();

            return result.getText();
            
            
        } catch (JMSException ex) {
            Logger.getLogger(Mesta.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return "EXCEPTION";
    
    } 

}
