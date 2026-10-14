/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ps3;

import entiteti.Audiosnimak;
import entiteti.Korisnik;
import entiteti.Ocena;
import entiteti.OcenaPK;
import entiteti.Paket;
import entiteti.Pretplata;
import entiteti.Slusanje;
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
public class MainPS3 {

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
        
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PS3PU");
        EntityManager em = emf.createEntityManager();
        
        JMSContext context = connFactory.createContext();
        JMSConsumer consumer = context.createConsumer(queue, "podsistem = 3");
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
                    case("omiljenoGET"):{
                        int idK = msg.getIntProperty("id");
                        
                        Korisnik k = em.find(Korisnik.class, idK);
                        
                        tekst = "NEUSPESNO:\nNe postoji korisnik sa id=" + idK;
                        
                        if (k!=null){
                            if (k.getAudiosnimakList().isEmpty()){
                                tekst = "USPESNO:\nKorisnik " + k.getIme() + " nema omiljenih audio snimaka";
                            }
                            else{
                                tekst = "USPESNO:\nOmiljeni audio snimci korisnika " + k.getIme() + " su:\n";
                                for (Audiosnimak a : k.getAudiosnimakList()){
                                    tekst += "\t" + a.getNaziv() + "\n";
                                }
                            }
                        }
                        
                        break;
                        
                    }
                    case("omiljenoPOST"):{
                        int idK = msg.getIntProperty("idK");
                        int idA = msg.getIntProperty("idA");
                        
                        Korisnik k = em.find(Korisnik.class, idK);
                        Audiosnimak a = em.find(Audiosnimak.class, idA);
                        
                        if (k == null){
                            tekst = "NEUSPESNO:\nNe postoji korisnik sa id=" + idK;
                        }
                        else if (a == null){
                            tekst = "NEUSPESNO:\nNe postoji audio snimak sa id=" + idA;
                        }
                        else{
                            List<Audiosnimak> lista = k.getAudiosnimakList();
                            if (lista.contains(a)){
                                tekst = "NEUSPESNO:\nAudio snimak '"+a.getNaziv()+"' je vec na listi omiljenih snimaka korisnika "+k.getIme();
                            }
                            else{
                                em.getTransaction().begin();
                                lista.add(a);
                                em.flush();
                                em.getTransaction().commit();
                                
                                tekst = "USPESNO:\nDodat je snimak '" + a.getNaziv()+"' na listu omiljenih audio snimaka korisnika "+k.getIme();
                            }
                        }
                        
                        break;
                    }
                    case("ocenaGET"):{
                        
                        int idA = msg.getIntProperty("id");
                        
                        Audiosnimak a = em.find(Audiosnimak.class, idA);
                        
                        tekst = "NEUSPESNO:\nNe postoji audiosnimak sa id=" + idA;
                        
                        if (a != null){
                            if (a.getOcenaList().isEmpty()){
                                tekst = "USPESNO:\nAudio snimak '" + a.getNaziv() + "' nema ni jednu ocenu";
                            }
                            else{
                                tekst = "USPESNO:\nOcene audio snimka '" + a.getNaziv() + "' su:\n";
                                for (Ocena o: a.getOcenaList()){
                                    Calendar c = Calendar.getInstance();
                                    c.setTime(o.getDatumVreme());
                                    int mesec = c.get(Calendar.MONTH)+1, godina = c.get(Calendar.YEAR), dan = c.get(Calendar.DAY_OF_MONTH);
                                    tekst += "\tocena: " + o.getOcena() + " korisnik: "+o.getKorisnik().getIme() + " "+ godina + "-" + mesec + "-" + dan + "\n";
                                }
                            }
                        }
                        
                        break;
                        
                    }
                    case("ocenaPUT"):{
                        
                        int idK = msg.getIntProperty("idK");
                        int idA = msg.getIntProperty("idA");
                        int ocena = msg.getIntProperty("ocena");
                        Korisnik k = em.find(Korisnik.class, idK);
                        Audiosnimak a = em.find(Audiosnimak.class, idA);
                        
                        if (k == null){
                            tekst = "NEUSPESNO:\nNe postoji korisnik sa id="+idK;
                        }
                        else if (a == null){
                            tekst = "NEUSPESNO:\nNe postoji audio snimak sa id="+idA;
                        }
                        else{
                            OcenaPK pk = new OcenaPK(idK, idA);
                            Ocena o = em.find(Ocena.class, pk);
                            
                            tekst = "NEUSPESNO:\nNe postoji ocena od strane korisnika "+ k.getIme() + " na audio snimku '" + a.getNaziv() + "'";
                            
                            if (o!=null){
                                if (ocena<1 || ocena>5){
                                    tekst = "NEUSPESNO:\nOcena mora da bude u opsegu [1-5]";
                                }
                                else{
                                    int stara = o.getOcena();
                                    em.getTransaction().begin();
                                    o.setOcena(ocena);
                                    em.flush();
                                    em.getTransaction().commit();
                                    
                                    tekst = "USPESNO:\nOcena korisnika "+k.getIme() + " na audio snimku '" + a.getNaziv() + "'  je promenjena sa "+stara +" na " + ocena;
                                }
                            }
                        }
                        
                        break;
                    
                    }
                    case("ocenaPOST"):{
                        try {
                            int idK = msg.getIntProperty("idK");
                            int idA = msg.getIntProperty("idA");
                            int ocena = msg.getIntProperty("ocena");
                            Korisnik k = em.find(Korisnik.class, idK);
                            Audiosnimak a = em.find(Audiosnimak.class, idA);

                            String datumVremeStr = msg.getStringProperty("datumVreme");
                            System.out.println(datumVremeStr);
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                            Date datumVreme= sdf.parse(datumVremeStr);
                        
                            if (k == null){
                                tekst = "ne postoji korisnik";
                            }
                            else if (a == null){
                                tekst = "ne postoji audio snimak";
                            }
                            else{
                                OcenaPK pk = new OcenaPK(idK, idA);
                                Ocena o = em.find(Ocena.class, pk);

                                tekst = "NEUSPESNO:\nVec postoji ocena";
                                
                                if (o==null){
                                    
                                    Boolean imaPretplatu = false;
                                    Calendar c = Calendar.getInstance();
                                    c.setTime(datumVreme);
                                    int mesec = c.get(Calendar.MONTH)+1, godina = c.get(Calendar.YEAR);
                                    List<Pretplata> lista = k.getPretplataList();
                                    for (Pretplata p: lista){
                                        Date datumPretplate = p.getDatum();
                                        c.setTime(datumPretplate);
                                        int mesecPretplate =c.get(Calendar.MONTH)+1, godinaPretplate = c.get(Calendar.YEAR);
                                        if (mesec == mesecPretplate && godina == godinaPretplate &&p.getIdPak().getId()>1){
                                            imaPretplatu = true;
                                            break;
                                        }
                                    }
                                    
                                    tekst = "NEUSPESNO:\nKorisnik nema odgovarajucu pretplatu";
                                    if (imaPretplatu){
                                        if (ocena<1 || ocena>5){
                                            tekst = "NEUSPESNO:\nOcena mora da bude u opsegu [1-5]";
                                        }
                                        else{
                                            o = new Ocena();
                                            o.setAudiosnimak(a);
                                            o.setKorisnik(k);
                                            o.setOcena(ocena);
                                            o.setOcenaPK(pk);
                                            o.setDatumVreme(datumVreme);
                                            em.getTransaction().begin();
                                            em.persist(o);
                                            em.flush();
                                            em.getTransaction().commit();
                                            tekst = "USPESNO:\nPostavljena je ocena korisnika "+ k.getIme() + " na audio snimku '" + a.getNaziv() + "'";
                                        }
                                    }
                                }
                            }

                            break;
                        } catch (ParseException ex) {
                            Logger.getLogger(MainPS3.class.getName()).log(Level.SEVERE, null, ex);
                            tekst = "pogresan format datuma";
                        }
                    
                    }
                    case("ocenaDELETE"):{
                        
                        int idK = msg.getIntProperty("idK");
                        int idA = msg.getIntProperty("idA");
                        Korisnik k = em.find(Korisnik.class, idK);
                        Audiosnimak a = em.find(Audiosnimak.class, idA);
                        
                        if (k == null){
                            tekst = "NEUSPESNO:\nNe postoji korisnik sa id="+idK;
                        }
                        else if (a == null){
                            tekst = "NEUSPESNO:\nNe postoji audio snimak sa id="+idA;
                        }
                        else{
                            OcenaPK pk = new OcenaPK(idK, idA);
                            Ocena o = em.find(Ocena.class, pk);
                            
                            tekst = "NEUSPESNO:\nNe postoji ocena na audio snimku '"+a.getNaziv()+"' od strane korisnika "+ k.getIme();
                            
                            if (o!=null){
                                em.getTransaction().begin();
                                em.remove(o);
                                em.getTransaction().commit();
                                tekst = "USPESNO:\nObrisana je ocena na audio snimku '"+a.getNaziv()+"' od strane korisnika "+ k.getIme();
                            }
                        }
                        
                        break;
                    
                    }
                    case("paketGET"):{
                        
                        List<Paket> lista = em.createQuery("SELECT p FROM Paket p", Paket.class).getResultList();
                        
                        if (lista.isEmpty()){
                            tekst = "USPESNO:'nNema paketa u sistemu";
                        }
                        else{
                            tekst = "USPESNO:\nPaketi u sistemu su:\n";
                            for (Paket p: lista){
                                tekst += "\t" + p.getId() + " " + p.getCena() + "\n";
                            }
                        }
                        
                        break;
                        
                    }
                    case("paketPUT"):{
                        
                        int id = msg.getIntProperty("id");
                        int cena = msg.getIntProperty("cena");
                        
                        Paket p = em.find(Paket.class, id);
                        tekst = "NEUSPESNO:\nNe postoji paket sa id="+id;
                        
                        if (p!=null){
                            if (cena<0){
                                tekst = "NEUSPESNO:\n cena mora biti pozitivna";
                            }
                            else{
                                int stara = p.getCena();
                                em.getTransaction().begin();
                                p.setCena(cena);
                                em.flush();
                                em.getTransaction().commit();
                                tekst = "USPESNO:\nCena paketa "+id+" je promenjena sa " + stara + " na " + cena;
                            }
                        }
                        
                        break;
                        
                    }
                    case("paketPOST"):{
                        
                        int cena = msg.getIntProperty("cena");
                        
                        if (cena<0){
                            tekst = "NEUSPESNO:\n cena mora biti pozitivna";
                        }
                        else{
                            Paket p = new Paket();
                            p.setCena(cena);

                            em.getTransaction().begin();
                            em.persist(p);
                            em.flush();
                            em.getTransaction().commit();
                            
                            tekst = "USPESNO:\nPaket je kreiran sa cenom " + cena;
                        }
                        break;
                        
                    }
                    case("slusanjeGET"):{
                        
                        int idA = msg.getIntProperty("idA");
                        
                        Audiosnimak a = em.find(Audiosnimak.class, idA);
                        
                        tekst = "NEUSPESNO:\nNe postoji audio snimak sa id="+idA;
                        
                        if (a!=null){
                            
                            List<Slusanje> lista = a.getSlusanjeList();
                            if (lista.isEmpty()){
                                tekst = "USPESNO:\nAudio snimak '" + a.getNaziv() + "' nema slusanja u sistemu";
                            }
                            
                            else{
                                tekst = "USPESNO:\nSlusanja audio snimka '" + a.getNaziv() + "' u sistemu su:\n";
                                for (Slusanje s: lista){
                                    Calendar c = Calendar.getInstance();
                                    c.setTime(s.getDatumVremePocetka());
                                    int mesec = c.get(Calendar.MONTH)+1, godina = c.get(Calendar.YEAR), dan = c.get(Calendar.DAY_OF_MONTH);
                                    tekst += "\t" + s.getIdKor().getIme() +" datum: " +godina+"-" + mesec + "-" + dan  + " pocetak: " + s.getPrviOdslusaniSekund() + " kraj: " + s.getZadnjiOdslusaniSekund() +"\n";
                                }
                            }
                            
                        }
                        
                        break;
                        
                    }
                    case("slusanjePOST"):{
                        try {
                            int idK = msg.getIntProperty("idK");
                            int idA = msg.getIntProperty("idA");
                            int pocetak = msg.getIntProperty("pocetak");
                            int kraj = msg.getIntProperty("kraj");
                            Korisnik k = em.find(Korisnik.class, idK);
                            Audiosnimak a = em.find(Audiosnimak.class, idA);

                            String datumVremeStr = msg.getStringProperty("datum");
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                            Date datumVreme= sdf.parse(datumVremeStr);
                        
                            if (k == null){
                                tekst = "NEUSPESNO:\nNe postoji korisnik sa id="+idK;
                            }
                            else if (a == null){
                                tekst = "NEUSPESNO:\nNe postoji audio snimak sa id="+idA;
                            }
                            else{
                                Boolean imaPretplatu = false;
                                Calendar c = Calendar.getInstance();
                                c.setTime(datumVreme);
                                int mesec = c.get(Calendar.MONTH), godina = c.get(Calendar.YEAR);
                                List<Pretplata> lista = k.getPretplataList();
                                for (Pretplata p: lista){
                                    Date datumPretplate = p.getDatum();
                                    c.setTime(datumPretplate);
                                    int mesecPretplate =c.get(Calendar.MONTH)+1, godinaPretplate = c.get(Calendar.YEAR);
                                    if (mesec == mesecPretplate && godina == godinaPretplate){
                                        imaPretplatu = true;
                                        break;
                                    }
                                }

                                tekst = "NEUSPESNO:\nKorisnik " + k.getIme() + " nema odgovarajucu pretplatu za datum";
                                if (imaPretplatu){
                                    if (kraj < pocetak || kraj>a.getTrajanje() || pocetak>a.getTrajanje() || kraj<0 || pocetak<0){
                                        tekst = "NEUSPESNO:\nPrvi i zadnji odslusani sekund moraju biti u opsegu trajanja audio snimka";
                                    }
                                    else{
                                        Slusanje s = new Slusanje();
                                        s.setDatumVremePocetka(datumVreme);
                                        s.setIdKor(k);
                                        s.setIdSni(a);
                                        s.setPrviOdslusaniSekund(pocetak);
                                        s.setZadnjiOdslusaniSekund(kraj);
                                        em.getTransaction().begin();
                                        em.persist(s);
                                        em.flush();
                                        em.getTransaction().commit();
                                        tekst = "USPESNO:Postavljeno je slusanje snimka '" + a.getNaziv() + "' korisnika " + k.getIme() + "";
                                    }
                                }
                            }
                           
                            break;
                        } catch (ParseException ex) {
                            Logger.getLogger(MainPS3.class.getName()).log(Level.SEVERE, null, ex);
                            tekst = "NEUSPESNO:\nPogresan format datuma";
                            break;
                        }
                    }
                    case("pretplataGET"):{
                        int idK = msg.getIntProperty("idK");
                        System.out.println(idK);
                        Korisnik k = em.find(Korisnik.class, idK);
                        
                        tekst = "NEUSPESNO:\nNe postoji korisnik sa id="+idK;
                        
                        if (k!=null){
                            if (k.getPretplataList().isEmpty()){
                                tekst = "USPESNO:\nKorisnik " + k.getIme() +" nema zabelezenih pretplata u sistemu";
                            }
                            else{
                                tekst = "USPESNO:\nPretplate korisnika " + k.getIme() +" u sistemu su:\n";
                                for (Pretplata p: k.getPretplataList()){
                                    Calendar c = Calendar.getInstance();
                                    c.setTime(p.getDatum());
                                    int mesec = c.get(Calendar.MONTH)+1, godina = c.get(Calendar.YEAR);
                                    tekst += "\tPaket " + p.getIdPak().getId() + " za mesec " + godina + "-" + mesec + "\n";
                                }
                            }
                        }
                        
                        break;                       
                        
                    }
                    case("pretplataPOST"):{
                        try {    
                            int idK = msg.getIntProperty("idK");
                            int idP = msg.getIntProperty("idP");
                            String datumStr = msg.getStringProperty("datum");
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

                            Date datum= sdf.parse(datumStr);

                            Korisnik k = em.find(Korisnik.class, idK);
                            Paket p = em.find(Paket.class, idP);

                            if (k == null){
                                tekst = "NEUSPESNO:\nNe postoji korisnik sa id="+idK;
                            }
                            else if (p == null){
                                tekst = "NEUSPESNO:\nNe postoji paket " + idP;
                            }
                            else{
                                
                                Calendar c = Calendar.getInstance();
                                c.setTime(datum);
                                c.set(Calendar.DAY_OF_MONTH, 1);
                                
                                Date datumPretplate = c.getTime();
                                
                                List<Pretplata> lista = k.getPretplataList();
                                
                                Pretplata postojeca = null;
                                int postojecaPretplata = 0;
                                for (Pretplata pt:lista){
                                    if (pt.getDatum().equals(datumPretplate) && pt.getIdPak().getId()>postojecaPretplata){
                                        postojecaPretplata = pt.getIdPak().getId();
                                        postojeca = pt;
                                    }
                                }
                                
                                if (postojecaPretplata>=p.getId()){
                                    tekst = "NEUSPESNO:\nKorisnik vec ima pretplatu koja obuhvata trazenu";
                                }
                                else{
                                    Pretplata pt = new Pretplata();
                                    pt.setCena(p.getCena());
                                    pt.setDatum(datumPretplate);
                                    pt.setIdKor(k);
                                    pt.setIdPak(p);
                                    em.getTransaction().begin();
                                    if(postojeca != null){
                                        em.remove(postojeca);
                                        tekst = "USPESNO:'nKorisniku " + k.getIme()+" uklonjena je pretplata na paket " + postojecaPretplata+" sa manjim mogucnostima i dodata je nova pretplata na paket "+ idP;
                                    }
                                    else{
                                        int godina = c.get(Calendar.YEAR), mesec = c.get(Calendar.MONTH)+1;
                                        tekst = "USPESNO:\nDodata je pretplata korisniku " + k.getIme() + " na paket "+ idP +" za mesec "+ godina + "-" + mesec;
                                    }
                                    em.persist(pt);
                                    em.flush();
                                    em.getTransaction().commit(); 
                                }
                            }
                        } catch (ParseException ex) {
                            Logger.getLogger(MainPS3.class.getName()).log(Level.SEVERE, null, ex);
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
                Logger.getLogger(MainPS3.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
