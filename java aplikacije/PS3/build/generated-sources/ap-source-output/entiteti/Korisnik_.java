package entiteti;

import entiteti.Audiosnimak;
import entiteti.Mesto;
import entiteti.Ocena;
import entiteti.Pretplata;
import entiteti.Slusanje;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2025-07-15T20:31:24")
@StaticMetamodel(Korisnik.class)
public class Korisnik_ { 

    public static volatile SingularAttribute<Korisnik, String> ime;
    public static volatile ListAttribute<Korisnik, Audiosnimak> audiosnimakList;
    public static volatile ListAttribute<Korisnik, Pretplata> pretplataList;
    public static volatile ListAttribute<Korisnik, Slusanje> slusanjeList;
    public static volatile SingularAttribute<Korisnik, Mesto> idMes;
    public static volatile ListAttribute<Korisnik, Audiosnimak> audiosnimakList1;
    public static volatile ListAttribute<Korisnik, Ocena> ocenaList;
    public static volatile SingularAttribute<Korisnik, Integer> godiste;
    public static volatile SingularAttribute<Korisnik, Integer> id;
    public static volatile SingularAttribute<Korisnik, String> pol;
    public static volatile SingularAttribute<Korisnik, String> email;

}