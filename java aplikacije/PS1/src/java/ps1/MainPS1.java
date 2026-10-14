/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ps1;

import entiteti.Korisnik;
import entiteti.Mesto;
import java.util.List;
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
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


/**
 *
 * @author milic
 */
public class MainPS1 {
    
//    @PersistenceContext
//    static EntityManager em;

    @Resource(lookup = "projekatConnFactory")
    static ConnectionFactory connFactory;
    
    @Resource(lookup = "zahtevQueue")
    static Queue queue;
    
    @Resource(lookup = "rezultatQueue")
    static Queue rezultat;
    
    public static void main(String[] args) {
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver OK");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver NOT FOUND");
            e.printStackTrace();
        }
        
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PS1PU");
        EntityManager em = emf.createEntityManager();
        
        JMSContext context = connFactory.createContext();
        JMSConsumer consumer = context.createConsumer(queue, "podsistem = 1");
        JMSProducer producer = context.createProducer();
        
        while (true){
        
            try {

                System.out.println("cekam");
                Message msg = consumer.receive();
                System.out.println("recieved");

                String zahtev = msg.getStringProperty("zahtev");
                
                System.out.println(zahtev);

                String tekst = "";
                TextMessage resMsg = context.createTextMessage();
                
                switch(zahtev){
                    case("mestoGET"):{

                        List<Mesto> lista = em.createQuery("SELECT m FROM Mesto m", Mesto.class).getResultList();
                        
                        if (lista.isEmpty()){
                            tekst = "USPESNO:\nNe postoji ni jedno mesto u sistemu";
                        }
                        else{
                            tekst = "USPESNO:\nMesta u sistemu su:\n";

                            for(Mesto m: lista){
                                tekst += "\t" + m.getNaziv() + "\n";
                            }
                        }
                        break;
                    }
                    case("mestoPOST"):{

                        String naziv = msg.getStringProperty("naziv");
                        
                        System.out.println(naziv);
                        
                        if (naziv == null){
                            break;
                        }

                        List<Mesto> postojeci = em.createQuery("SELECT m FROM Mesto m WHERE m.naziv = :naziv").setParameter("naziv", naziv).getResultList();
                        tekst = "NEUSPESNO:\nVec postoji mesto sa nazivom " + naziv;

                        if (postojeci.isEmpty()){
                            Mesto m = new Mesto();
                            m.setNaziv(naziv);
                            
                            em.getTransaction().begin();
                            em.persist(m);
                            em.flush();
                            em.getTransaction().commit();
                            tekst = "USPESNO:\nKreirano je novo mesto "+naziv;
                        }
                        
                        System.out.println(tekst);
                        break;
                    }
                    case ("korisnikGET"):{
                        
                        List<Korisnik> lista = em.createQuery("SELECT k FROM Korisnik k", Korisnik.class).getResultList();
                        
                        if (lista.isEmpty()){
                            tekst = "USPESNO:\nNe postoji ni jedan korisnik u sistemu";
                        }
                        else{
                            tekst = "USPESNO:\nKorisnici u sistemu su: \n";
                            for(Korisnik k: lista){
                                tekst += k.getId() + "\t" + " "+ k.getIme() + " (" + k.getPol() +", " + k.getGodiste()+") email: "  + k.getEmail()+ " iz mesta " + k.getMesto().getNaziv()+"\n";
                            }
                        }
                        break;
                    }
                    case("korisnikPUTemail"):{
                        
                        int id = msg.getIntProperty("id");
                        String email = msg.getStringProperty("email");
                        
                        Korisnik k = em.find(Korisnik.class, id);
                        
                        tekst = "NEUSPESNO:\nNema korisnika sa id=" +id;
                        
                        List<Korisnik> listaK = em.createQuery("SELECT k FROM Korisnik  k WHERE k.email = :email", Korisnik.class).setParameter("email", email).getResultList();

                        if (!listaK.isEmpty()){
                            tekst = "NEUSPESNO:\nVec postoji korisnik sa email-om " + email;
                        }
                        
                        else if (k != null){
                            String stari = k.getEmail();
                            em.getTransaction().begin();
                            k.setEmail(email);
                            em.flush();
                            em.getTransaction().commit();
                            tekst = "USPESNO:\nPromenjen je email korisnika " + k.getIme() +  " sa " + stari + " na " + email;
                            
                        }
                        
                        break;
                        
                    }
                    case ("korisnikPUTmesto"):{
                        int id = msg.getIntProperty("id");
                        String mesto = msg.getStringProperty("mesto");
                        
                        Korisnik k = em.find(Korisnik.class, id);
                        
                        tekst = "NEUSPESNO:\nNema korisnika sa id=" + id;
                        
                        List<Mesto> m = em.createQuery("SELECT m FROM Mesto m WHERE m.naziv = :naziv", Mesto.class).setParameter("naziv", mesto).getResultList();
                        
                        if (m.isEmpty()){
                            tekst = "NEUSPESNO:\nNe postoji mesto " + mesto;
                        }
                        
                        else if (k != null){
                            String staro = k.getMesto().getNaziv();
                            em.getTransaction().begin();
                            k.setMesto(m.get(0));
                            em.flush();
                            em.getTransaction().commit();
                            tekst = "USPESNO:\nPromenjeno je mesto korisnika " + k.getIme() + " sa " + staro + " na " + mesto;
                            
                        }
                        break;
                        
                    }
                    case ("korisnikPOST"):{
                        String ime = msg.getStringProperty("ime");
                        String email = msg.getStringProperty("email");
                        String pol = msg.getStringProperty("pol");
                        int godiste = msg.getIntProperty("godiste");
                        String mesto = msg.getStringProperty("mesto");
                        
                        List<Korisnik> listaK = em.createQuery("SELECT k FROM Korisnik  k WHERE k.email = :email", Korisnik.class).setParameter("email", email).getResultList();
                        
                        List<Mesto> listaM = em.createQuery("SELECT m FROM Mesto m WHERE m.naziv = :naziv", Mesto.class).setParameter("naziv", mesto).getResultList();
                        
                        if (!listaK.isEmpty()){
                            tekst = "NEUSPESNO:\nVec postoji korisnik sa email-om " + email;
                        }
                        else if (listaM.isEmpty()){
                            tekst = "NEUSPESNO:\nNe postoji mesto " + mesto;
                        }
                        else{
                            
                            if (godiste<1900||godiste>2015){
                                tekst = "NEUSPESNO:\nLose uneto godiste korisnika (" + godiste + ")";
                                break;
                            }
                            if (!pol.equals("M")&&!pol.equals("Z")){
                                tekst = "NEUSPESNP:\nLose unet pol korisnika (" + pol + ")";
                                break;
                            }
                            Korisnik k = new Korisnik();
                            k.setEmail(email);
                            k.setGodiste(godiste);
                            k.setIme(ime);
                            k.setMesto(listaM.get(0));
                            k.setPol(pol);
                            
                            em.getTransaction().begin();
                            em.persist(k);
                            em.flush();
                            em.getTransaction().commit();
                            tekst = "USPESNO:\nDodat je korisnik:\n" +  k.getId() + "\t" + " "+ k.getIme() + " (" + k.getPol() +", " + k.getGodiste()+") email: "  + k.getEmail()+ " iz mesta " + k.getMesto().getNaziv()+"\n";; 
                        }
                        break;
                    }
                    default:{
                        tekst = "GRESKA: poslat je los zahtev";
                    }
                }
                System.out.println(tekst);
                resMsg.setText(tekst);
                resMsg.setBooleanProperty("rezultat", true);
                resMsg.setStringProperty("zahtev", zahtev);
                resMsg.setIntProperty("podsistem", 1);
                resMsg.setJMSCorrelationID(msg.getJMSCorrelationID());
                
                producer.send(rezultat, resMsg);
                System.out.println("poslata je poruka");

               
            } catch (JMSException ex) {
                Logger.getLogger(MainPS1.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
