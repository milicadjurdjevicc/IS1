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

@Path("audiosnimak")
@Produces(MediaType.APPLICATION_JSON)
public class AudioSnimci {
    
    @Resource(lookup = "projekatConnFactory")
    ConnectionFactory connFactory;
    
    @Resource(lookup = "zahtevQueue")
    Queue queue;
    
    @Resource(lookup = "rezultatQueue")
    Queue rezultat;
    
    @GET
    public String dohvatiSnimke(){
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 2);
            msg.setStringProperty("zahtev", "snimakGET");
            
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
    
    @GET
    @Path("kategorija/{id}")
    public String dohvatiKategorijeSnimka(@PathParam ("id") int id){
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 2);
            msg.setStringProperty("zahtev", "snimakGETkategorija");
            msg.setIntProperty("id", id);
            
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
    
    @PUT
    @Path("naziv")
    public String promeniNaziv(@FormParam ("id") int id, @FormParam ("naziv") String naziv, @FormParam("idK") int idK){
         try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 2);
            msg.setStringProperty("zahtev", "snimakPUTnaziv");
            msg.setIntProperty("id", id);
            msg.setStringProperty("naziv", naziv);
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
    
    @PUT
    @Path("kategorija")
    public String dodajKategoriju(@FormParam ("id") int id, @FormParam ("kategorija") String kategorija, @FormParam("idK") int idK){
         try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 2);
            msg.setStringProperty("zahtev", "snimakPUTkategorija");
            msg.setIntProperty("id", id);
            msg.setStringProperty("kategorija", kategorija);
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
    
    @POST
    public String napraviSnimak(@FormParam ("naziv") String naziv, @FormParam ("trajanje") int trajanje, @FormParam("id") int idVlasnik, @FormParam ("datum") String datum){
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 2);
            msg.setStringProperty("zahtev", "snimakPOST");
            
            msg.setStringProperty("naziv", naziv);
            msg.setIntProperty("trajanje", trajanje);
            msg.setIntProperty("idVlasnika", idVlasnik);
            msg.setStringProperty("datum", datum);
            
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
    
    @DELETE
    @Path("{id}/{idK}")
    public String izbrisiSnimak(@PathParam ("id") int id, @PathParam ("idK") int idK){
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 2);
            msg.setStringProperty("zahtev", "snimakDELETE");
            
            msg.setIntProperty("id", id);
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
