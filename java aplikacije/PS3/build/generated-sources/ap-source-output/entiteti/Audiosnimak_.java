package entiteti;

import entiteti.Korisnik;
import entiteti.Ocena;
import entiteti.Slusanje;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2025-07-15T20:31:24")
@StaticMetamodel(Audiosnimak.class)
public class Audiosnimak_ { 

    public static volatile SingularAttribute<Audiosnimak, Korisnik> idKor;
    public static volatile SingularAttribute<Audiosnimak, Date> datumPostavljanja;
    public static volatile ListAttribute<Audiosnimak, Slusanje> slusanjeList;
    public static volatile SingularAttribute<Audiosnimak, Integer> trajanje;
    public static volatile ListAttribute<Audiosnimak, Ocena> ocenaList;
    public static volatile SingularAttribute<Audiosnimak, String> naziv;
    public static volatile SingularAttribute<Audiosnimak, Integer> id;
    public static volatile ListAttribute<Audiosnimak, Korisnik> korisnikList;

}