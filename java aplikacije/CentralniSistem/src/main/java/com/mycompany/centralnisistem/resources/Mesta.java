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
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 *
 * @author milic
 */

@Path("mesto")
@Produces(MediaType.APPLICATION_JSON)
public class Mesta {
    
    @Resource(lookup = "projekatConnFactory")
    ConnectionFactory connFactory;
    
    @Resource(lookup = "zahtevQueue")
    Queue queue;
    
    @Resource(lookup = "rezultatQueue")
    Queue rezultat;
    
    @GET
    public String dohvatiSvaMesta(){
        
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            msg.setIntProperty("podsistem", 1);
            msg.setStringProperty("zahtev", "mestoGET");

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
    public String napraviMesto(@FormParam ("naziv") String naziv){
        
        try {
            JMSContext context = connFactory.createContext();
            JMSProducer producer = context.createProducer();
            
            Message msg = context.createMessage();
            
            msg.setIntProperty("podsistem", 1);
            msg.setStringProperty("zahtev", "mestoPOST");
            msg.setStringProperty("naziv", naziv);
            
            String correlationID = java.util.UUID.randomUUID().toString();
            msg.setJMSCorrelationID(correlationID);
            
            producer.send(queue, msg);
            
//            JMSConsumer consumer = context.createConsumer(rezultat, "zahtev = 'mestoPOST'");
            JMSConsumer consumer = context.createConsumer(rezultat, "JMSCorrelationID = '" + correlationID + "'");
            
            TextMessage result = (TextMessage)consumer.receive();
            
            return result.getText();
            
        } catch (JMSException ex) {
            Logger.getLogger(Mesta.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return "EXCEPTION";
    }
    
}
