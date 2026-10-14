/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ps2;

import entiteti.Audiosnimak;
import entiteti.Kategorija;
import entiteti.Korisnik;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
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
public class MainPS2 {
    
    @Resource(lookup = "projekatConnFactory")
    static ConnectionFactory connFactory;
    
    @Resource(lookup = "zahtevQueue")
    static Queue queue;
    
    @Resource(lookup = "rezultatQueue")
    static Queue rezultat;
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver OK");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver NOT FOUND");
            e.printStackTrace();
        }
        
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PS2PU");
        EntityManager em = emf.createEntityManager();
        
        JMSContext context = connFactory.createContext();
        JMSConsumer consumer = context.createConsumer(queue, "podsistem = 2");
        JMSProducer producer = context.createProducer();
        
        while (true){
        
            try {

                System.out.println("cekam");
                Message msg = consumer.receive();
                System.out.println("recieved");

                String zahtev = msg.getStringProperty("zahtev");
                System.out.println(zahtev);
                TextMessage resMsg = context.createTextMessage();
                String tekst;
                
                switch(zahtev){
                    case ("kategorijaGET"):{
                       List<Kategorija> lista = em.createQuery("SELECT k FROM Kategorija k", Kategorija.class).getResultList();
                       if (lista.isEmpty()){
                           tekst=  "USPESNO:\nNe postoji nijedna kategorija audio snimaka u sistemu";
                       }
                       else{
                        tekst = "USPESNO:\nKategorije audio snimaka u sistemu su:\n";
                        for (Kategorija k:lista){
                            tekst += "\t" + k.getNaziv() + "\n";
                        }
                       }
                       break;
                    }
                    case ("kategorijaPOST"):{
                        String naziv = msg.getStringProperty("naziv");
                        
                        List<Kategorija> lista = em.createQuery("SELECT k FROM Kategorija k WHERE k.naziv = :naziv", Kategorija.class).setParameter("naziv", naziv).getResultList();
                        
                        tekst = "NEUSPESNO:\nVec postoji kategorija sa nazivom " +naziv;
                        
                        if (lista.isEmpty()){
                            
                            Kategorija k = new Kategorija();
                            k.setNaziv(naziv);
                            
                            em.getTransaction().begin();
                            em.persist(k);
                            em.flush();
                            em.getTransaction().commit();
                            
                            tekst = "USPESNO:\nKreirana je kategorija " + naziv;
                           
                        }
                        
                        break;
                    }
                    case ("snimakGET"):{
                        
                        List<Audiosnimak> lista = em.createQuery("SELECT a FROM Audiosnimak a", Audiosnimak.class).getResultList();
                        if (lista.isEmpty()){
                            tekst = "USPESNO:\nNe postoji ni jedan audio snimak u sistemu";
                        }
                        else{
                            tekst = "USPESNO:\nAudio snimci u sistemu su:\n";
                            for (Audiosnimak a: lista){
                                Calendar c = Calendar.getInstance();
                                c.setTime(a.getDatumPostavljanja());
                                int mesec = c.get(Calendar.MONTH)+1, godina = c.get(Calendar.YEAR), dan = c.get(Calendar.DAY_OF_MONTH);
                                tekst += a.getId() + "\t'" + a.getNaziv() + "' (" + a.getTrajanje() + ", "+ godina + "-" + mesec + "-" + dan + ") "+ " vlasnik: " + a.getIdKor().getIme() + "(" + a.getIdKor().getId() + ")\n";
                            }
                        }
                        
                        break;
                        
                    }
                    case ("snimakGETkategorija"):{
                        
                        int id = msg.getIntProperty("id");
                        Audiosnimak a = em.find(Audiosnimak.class, id);
                        
                        tekst = "NEUSPESNO:\nNe postoji snimak sa id=" + id;
                        
                        if (a != null){
                            
                            List<Kategorija> lista = a.getKategorijaList();
                            if (lista.isEmpty()){
                                tekst = "USPESNO:\nAudio snimak '"+a.getNaziv() + "' nema kategorija";
                            }
                            else{
                                tekst = "USPESNO:\nKategorije snimka '" + a.getNaziv() + "':\n";

                                for (Kategorija k : lista){
                                    tekst += "\t" + k.getNaziv() + "\n";
                                }
                            }
                        }

                        break;
                        
                    }
                    case("snimakPUTnaziv"):{
                        int idK = msg.getIntProperty("idK");
                        int id = msg.getIntProperty("id");
                        String naziv = msg.getStringProperty("naziv");
                        Audiosnimak a = em.find(Audiosnimak.class, id);
                        Korisnik k = em.find(Korisnik.class, idK);
                        
                        tekst = "NEUSPESNO:\nNe postoji audio snimak sa id="+id;
                        
                        if (a != null){
                            if (k == null){
                                tekst = "NEUSPESNO:\nNe postoji korisnik sa id="+idK;
                            }
                            else if (k!=a.getIdKor()){
                                tekst = "NEUSPESNO:\nKorisnik " + k.getIme() + " nije vlasnik audio snimka + '" + a.getNaziv() + "'";
                            }
                            else{
                                String stari = a.getNaziv();
                                em.getTransaction().begin();
                                a.setNaziv(naziv);
                                em.flush();
                                em.getTransaction().commit();
                                tekst = "USPESNO:\nPromenjen je naziv snimka sa '" + stari + "' u '" + naziv + "'";
                            }
                        }

                        break;
                    }
                    case("snimakPUTkategorija"):{
                        int idK = msg.getIntProperty("idK");
                        int id = msg.getIntProperty("id");
                        String kategorija = msg.getStringProperty("kategorija");
                        Audiosnimak a = em.find(Audiosnimak.class, id);
                        Korisnik k = em.find(Korisnik.class, idK);
                        
                        tekst = "NEUSPESNO:\nNe postoji snimak sa id=" + id;
                        
                        if (a != null){
                            if (k == null){
                                tekst = "NEUSPESNO:\nNe postoji korisnik sa id="+idK;
                            }
                            else if (k!=a.getIdKor()){
                                tekst = "NEUSPESNO:\nKorisnik " + k.getIme() + " nije vlasnik audio snimka + '" + a.getNaziv() + "'";
                            }
                            else{
                                List<Kategorija> lista = em.createQuery("SELECT k FROM Kategorija k WHERE k.naziv = :naziv", Kategorija.class).setParameter("naziv", kategorija).getResultList();

                                tekst = "NEUSPESNO\nNe postoji kategorija " + kategorija;

                                if (!lista.isEmpty()){
                                    Kategorija kt = lista.get(0);
                                    List<Audiosnimak> snimci = kt.getAudiosnimakList();
                                    if (snimci.contains(a)){
                                        tekst = "NEUSPESNO:\nSnimak '" + a.getNaziv() + "' vec pripada kategoriji " + kategorija;
                                    }
                                    else{
                                        snimci.add(a);

                                        em.getTransaction().begin();
                                        kt.setAudiosnimakList(snimci);
                                        em.flush();
                                        em.getTransaction().commit();

                                        tekst = "USPESNO:\nSnimku '"+ a.getNaziv() + "' je dodata kategorija " + kategorija;
                                    }
                                }
                            }
                        }

                        break;
                    }
                    case ("snimakPOST"):{
                        
                        try {
                            String naziv = msg.getStringProperty("naziv");
                            int trajanje = msg.getIntProperty("trajanje");
                            int idV = msg.getIntProperty("idVlasnika");
                            String datumStr = msg.getStringProperty("datum");

                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                            Date datum = sdf.parse(datumStr);
                            
                            Korisnik k = em.find(Korisnik.class, idV);
                            
                            tekst = "NEUSPENO:\nNe postoji korisnik sa id=" + idV;
                            
                            if (k!=null){
                                
                                //OBAVEZNO proveri paket za datum za vlasnika
                                Calendar c = Calendar.getInstance();
                                c.setTime(datum);
                                int mesec = c.get(Calendar.MONTH)+1, godina = c.get(Calendar.YEAR), dan = c.get(Calendar.DAY_OF_MONTH);
                                
                                String g = godina + "";
                                String m;
                                if (mesec>10) m = mesec + "";
                                else m = "0" + mesec;
                                String sablon = g + "-" + m + "-%";
                                
                                List<Object> lista = em.createNativeQuery("SELECT * FROM pretplata WHERE idKor = ? AND idPak = 3 AND datum LIKE ?").setParameter(1, idV).setParameter(2, sablon).getResultList();
                                if (lista.isEmpty()){
                                    tekst = "NEUSPESNO:\nKorisnik " + k.getIme() + " nema odgovarajuci paket za prosledjeni datum";
                                }
                                else{
                                    if (trajanje<0){
                                        tekst = "NEUSPESNO:\nTrajanje audio snimka mora biti pozitivan broj";
                                    }
                                    else{
                                        Audiosnimak a = new Audiosnimak();
                                        a.setDatumPostavljanja(datum);
                                        a.setIdKor(k);
                                        a.setNaziv(naziv);
                                        a.setTrajanje(trajanje);

                                        em.getTransaction().begin();
                                        em.persist(a);
                                        em.flush();
                                        em.getTransaction().commit();
                                        
                                        tekst = "USPESNO:\nDodat je novi audio snimak \n'" + a.getId() + "'\t'" + a.getNaziv() + "' (" + a.getTrajanje() + ", "+ godina + "-" + mesec + "-" + dan + ") "+ " vlasnik: " + a.getIdKor().getIme() + "(" + a.getIdKor().getId() + ")\n";
                                    }
                                }
                            }
                            
                        } catch (ParseException ex) {
                            Logger.getLogger(MainPS2.class.getName()).log(Level.SEVERE, null, ex);
                            tekst = "NEUSPESNO:\nPogresan format datuma";
                        }
                        
                        break;
                        
                    }
                    case ("snimakDELETE"):{
                        int id = msg.getIntProperty("id");
                        int idK = msg.getIntProperty("idK");
                        
                        Audiosnimak a = em.find(Audiosnimak.class, id);
                        
                        tekst = "NEUSPESNO:\nNe postoji audio snimak sa id=" + id;
                        
                        if (a != null){
                            
                            if (a.getIdKor().getId()!=idK){
                                Korisnik k = em.find(Korisnik.class, idK);
                                tekst = "NEUSPESNO:\nKorisnik " + k.getIme() +" nije vlasnik audio snimka '" + a.getNaziv() + "'";
                                System.out.println(idK);
                                System.out.println(a.getIdKor().getId());
                            }
                            else{
                                em.getTransaction().begin();
                                em.createNativeQuery("DELETE FROM ocena WHERE idSni = ?").setParameter(1, id).executeUpdate();
                                em.createNativeQuery("DELETE FROM slusanje WHERE idSni = ?").setParameter(1, id).executeUpdate();
                                List<Korisnik> lista = em.createQuery("SELECT k FROM Korisnik k" ,Korisnik.class).getResultList();
                                for (Korisnik k: lista){
                                    if (k.getAudiosnimakList().contains(a)){
                                        List<Audiosnimak> nova = k.getAudiosnimakList();
                                        nova.remove(a);
                                        k.setAudiosnimakList(nova);
                                    }
                                }
                                
                                em.remove(a);
                                em.getTransaction().commit();
                                tekst = "USPESNO:\nIzbrisan je audio snimak '" + a.getNaziv() + "'";
                            }
                            
                        }
                        
                        break;
                    }
                    default:{
                        tekst = "GRESKA" + zahtev;
                    }
                }

                
                System.out.println(tekst);
                resMsg.setText(tekst);
                resMsg.setJMSCorrelationID(msg.getJMSCorrelationID());
                
                producer.send(rezultat, resMsg);
                System.out.println("poslata je poruka");

               
            } catch (JMSException ex) {
                Logger.getLogger(MainPS2.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
